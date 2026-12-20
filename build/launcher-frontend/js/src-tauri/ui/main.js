import { wireDialog } from "./dialog.js";
import { $, button, errText, h, input, setBar, setMsg, show } from "./dom.js";
import { refreshCardArt, refreshShowdownCries, wireExtras } from "./extras.js";
import { wireFiles } from "./files.js";
import { pollHostStatus, startHostScreen, stopHostScreen, wireHost } from "./host.js";
import { loadNews, wireNews } from "./news.js";
import { refreshPlayServer, wirePlay } from "./play.js";
import { loadReportView, wireReport } from "./report.js";
import { ownerToolsView } from "./ownerTools.js";
import { renderServers, wireServers } from "./servers.js";
import { renderSettings, wireSettings } from "./settings.js";
import { S, isTestBuild, nav, ownerToolsUnlocked } from "./state.js";
const VIEWS = ["login", "play", "servers", "news", "files", "settings", "extras", "mods", "report", "host"];
// ---------- owner tools ----------
function ownerView() {
    return ownerToolsView({ testBuild: isTestBuild(), unlocked: ownerToolsUnlocked() });
}
/**
 * Show or hide the owner's tools (the Host tab and the Settings "Server admin" card). Run at start
 * and again when the app switches them live (a second start with --owner-tools=on|off).
 */
function applyOwnerTools() {
    const view = ownerView();
    show("railHostPill", view.hostTab);
    show("setAdminCard", view.adminSettings);
    if (!view.hostTab && document.body.classList.contains("route-host"))
        go("play");
}
// ---------- routing ----------
function go(view) {
    if (!VIEWS.includes(view))
        return;
    const v = view;
    if (v === "host" && !ownerView().hostTab)
        return;
    for (const name of VIEWS)
        show("view-" + name, name === v);
    document.body.className = "route-" + v;
    for (const b of document.querySelectorAll("#rail [data-view]")) {
        if (b.dataset.view === v)
            b.setAttribute("aria-current", "page");
        else
            b.removeAttribute("aria-current");
    }
    onViewShown(v);
}
function onViewShown(view) {
    if (view === "host")
        startHostScreen();
    else
        stopHostScreen();
    // The hosted entry is drawn from the instance's ports, so re-read it first.
    if (view === "servers")
        void pollHostStatus().then(renderServers);
    // The admin-token placeholder depends on whether this PC hosts the server.
    if (view === "settings")
        void pollHostStatus().then(renderSettings);
    if (view === "extras") {
        void refreshCardArt();
        void refreshShowdownCries();
    }
    if (view === "play" || view === "files")
        void refreshPlayServer();
    if (view === "report")
        void loadReportView();
    if (view === "news")
        void loadNews();
    if (view === "mods")
        void loadMods();
}
function wireRail() {
    for (const b of document.querySelectorAll("#rail [data-view]")) {
        b.addEventListener("click", () => go(b.dataset.view));
    }
}
// ---------- window chrome ----------
function wireTitlebar() {
    $("winMin").addEventListener("click", () => void S.api.minimizeWindow());
    $("winMax").addEventListener("click", () => void S.api.toggleMaximizeWindow());
    $("winClose").addEventListener("click", () => void S.api.closeWindow());
}
function setAcctMenu(open) {
    show("acctMenu", open);
    $("acctBtn").setAttribute("aria-expanded", String(open));
    if (open)
        $("logoutBtn").focus();
}
// ---------- Dark Glass login: saved password, auto-login, server status, news ----------
// The launcher's backend only remembers the username (config.json). The password is kept here, in
// this launcher's own WebView storage, encrypted with an AES-GCM key that WebCrypto marks as
// non-extractable (the raw key can't be read back by script). It stays on this Windows account.
const CRED_DB = "monmmo-darkglass";
const CRED_STORE = "kv";
const AUTO_KEY = "darkglass.autoLogin";
function credDb() {
    return new Promise((resolve, reject) => {
        const req = indexedDB.open(CRED_DB, 1);
        req.onupgradeneeded = () => req.result.createObjectStore(CRED_STORE);
        req.onsuccess = () => resolve(req.result);
        req.onerror = () => reject(req.error);
    });
}
async function kv(mode, fn) {
    const db = await credDb();
    try {
        return await new Promise((resolve, reject) => {
            const tx = db.transaction(CRED_STORE, mode);
            const req = fn(tx.objectStore(CRED_STORE));
            tx.oncomplete = () => resolve(req?.result);
            tx.onerror = () => reject(tx.error);
            tx.onabort = () => reject(tx.error);
        });
    }
    finally {
        db.close();
    }
}
async function credKey() {
    let key = await kv("readonly", (st) => st.get("key"));
    if (!key) {
        key = await crypto.subtle.generateKey({ name: "AES-GCM", length: 256 }, false, ["encrypt", "decrypt"]);
        await kv("readwrite", (st) => st.put(key, "key"));
    }
    return key;
}
async function savePassword(username, password) {
    const key = await credKey();
    const iv = crypto.getRandomValues(new Uint8Array(12));
    const data = await crypto.subtle.encrypt({ name: "AES-GCM", iv }, key, new TextEncoder().encode(password));
    await kv("readwrite", (st) => st.put({ username, iv, data }, "cred"));
}
async function loadPassword(username) {
    const rec = await kv("readonly", (st) => st.get("cred"));
    if (!rec || rec.username !== username)
        return "";
    const key = await credKey();
    const plain = await crypto.subtle.decrypt({ name: "AES-GCM", iv: rec.iv }, key, rec.data);
    return new TextDecoder().decode(plain);
}
async function forgetPassword() {
    try {
        await kv("readwrite", (st) => st.delete("cred"));
    }
    catch { /* nothing saved */ }
}
function autoLoginOn() {
    try { return localStorage.getItem(AUTO_KEY) === "1"; } catch { return false; }
}
function setAutoLogin(on) {
    try { on ? localStorage.setItem(AUTO_KEY, "1") : localStorage.removeItem(AUTO_KEY); } catch { /* storage off */ }
}
function wireLoginExtras() {
    const remember = input("rememberMe");
    const auto = input("autoLogin");
    // Auto-Login needs a saved password, so it switches Remember Me on; turning Remember Me off
    // turns Auto-Login off and forgets the saved password straight away.
    auto.addEventListener("change", () => {
        if (auto.checked)
            remember.checked = true;
        else
            setAutoLogin(false);
    });
    remember.addEventListener("change", () => {
        if (!remember.checked) {
            auto.checked = false;
            setAutoLogin(false);
            void forgetPassword();
            void S.api.updateConfig({ rememberCredentials: false, rememberedUsername: "" }).then((c) => { S.config = c; }).catch(() => { });
        }
    });
    $("loginEye").addEventListener("click", () => {
        const pass = input("loginPass");
        const showIt = pass.type === "password";
        pass.type = showIt ? "text" : "password";
        $("loginEye").setAttribute("aria-pressed", String(showIt));
        $("loginEye").setAttribute("aria-label", showIt ? "Hide password" : "Show password");
    });
    $("loginForgot").addEventListener("click", () => {
        setMsg("loginMsg", "The launcher has no password reset yet. Ask a MonMMO admin to reset it for you.", "info");
    });
    $("loginNewsMore").addEventListener("click", () => {
        const panel = document.querySelector(".lg-news");
        const all = !panel.classList.contains("all");
        panel.classList.toggle("all", all);
        $("loginNewsMore").textContent = all ? "Show Less" : "View All News";
        void loadLoginNews();
    });
}
let loginNewsItems = [];
function renderLoginNews() {
    const list = $("loginNews");
    const all = document.querySelector(".lg-news").classList.contains("all");
    list.textContent = "";
    const items = all ? loginNewsItems : loginNewsItems.slice(0, 3);
    for (const item of items) {
        const m = /^(\d{4})-(\d{2})-(\d{2})/.exec(item.date ?? "");
        const row = document.createElement(item.url ? "button" : "div");
        if (item.url) {
            row.type = "button";
            row.title = `Open ${item.url}`;
            row.addEventListener("click", () => void S.api.openExternal(item.url));
        }
        if (m) {
            const d = document.createElement("span");
            d.className = "d";
            d.textContent = `[${m[2]}/${m[3]}]`;
            row.append(d);
        }
        row.append(item.title ?? "");
        const li = document.createElement("li");
        li.append(row);
        list.append(li);
    }
    if (items.length === 0) {
        const li = document.createElement("li");
        li.className = "empty";
        li.textContent = "No news right now.";
        list.append(li);
    }
    show("loginNewsMore", loginNewsItems.length > 3);
}
async function loadLoginNews() {
    try {
        const state = await S.api.getNews();
        loginNewsItems = state.items ?? [];
    }
    catch {
        loginNewsItems = [];
    }
    renderLoginNews();
}
function selectedServer() {
    const c = S.config;
    if (c.selectedServerId && c.selectedServerId !== "official") {
        const s = (c.savedServers ?? []).find((x) => x.id === c.selectedServerId);
        if (s)
            return s;
    }
    return { host: c.officialServer.host, loginPort: c.officialServer.loginPort };
}
let statusTimer = null;
async function refreshLoginStatus() {
    const box = $("loginStatus");
    if (!document.body.classList.contains("route-login"))
        return;
    const srv = selectedServer();
    const t0 = performance.now();
    let up = false;
    try {
        const [st] = await S.api.checkPorts(srv.host, [srv.loginPort]);
        up = !!st?.up;
    }
    catch {
        up = false;
    }
    const ms = Math.max(1, Math.round(performance.now() - t0));
    box.classList.remove("wait", "down");
    if (!up)
        box.classList.add("down");
    $("loginStatusText").textContent = up ? "SERVER: ONLINE" : "SERVER: OFFLINE";
    $("loginStatusPing").textContent = up ? `Ping: ${ms}ms` : srv.host;
}
function startLoginStatus() {
    $("loginStatus").classList.add("wait");
    void refreshLoginStatus();
    if (statusTimer === null)
        statusTimer = setInterval(() => void refreshLoginStatus(), 30000);
}
/** Fill the form from what was remembered; returns true when auto-login should run. */
async function restoreRemembered() {
    const c = S.config;
    if (!(c.rememberCredentials && c.rememberedUsername)) {
        await forgetPassword();
        setAutoLogin(false);
        return false;
    }
    input("loginUser").value = c.rememberedUsername;
    input("rememberMe").checked = true;
    let pass = "";
    try {
        pass = await loadPassword(c.rememberedUsername);
    }
    catch {
        pass = "";
    }
    if (pass)
        input("loginPass").value = pass;
    const auto = autoLoginOn() && !!pass;
    input("autoLogin").checked = auto;
    return auto;
}
// ---------- auth ----------
function setAuthTab(signup) {
    $("tabLogin").classList.toggle("on", !signup);
    $("tabSignup").classList.toggle("on", signup);
    $("tabLogin").setAttribute("aria-selected", String(!signup));
    $("tabSignup").setAttribute("aria-selected", String(signup));
    show("loginForm", !signup);
    show("signupForm", signup);
}
function wireAuth() {
    $("tabLogin").addEventListener("click", () => setAuthTab(false));
    $("tabSignup").addEventListener("click", () => setAuthTab(true));
    $("loginForm").addEventListener("submit", async (e) => {
        e.preventDefault();
        const username = input("loginUser").value.trim();
        const password = input("loginPass").value;
        const remember = input("rememberMe").checked;
        const auto = remember && input("autoLogin").checked;
        setMsg("loginMsg", "Logging in…");
        button("loginSubmit").disabled = true;
        try {
            const res = await S.api.login(username, password);
            if (res.ok) {
                S.config = await S.api.updateConfig({ rememberCredentials: remember, rememberedUsername: remember ? username : "" });
                try {
                    if (remember)
                        await savePassword(username, password);
                    else
                        await forgetPassword();
                }
                catch (err) {
                    console.warn("could not save the password", err);
                }
                setAutoLogin(auto);
                setMsg("loginMsg", "");
                enterApp(res.username ?? username);
            }
            else {
                setMsg("loginMsg", res.message ?? "Login failed.", "bad");
            }
        }
        catch (err) {
            setMsg("loginMsg", "Login failed: " + errText(err), "bad");
        }
        finally {
            button("loginSubmit").disabled = false;
        }
    });
    $("signupForm").addEventListener("submit", async (e) => {
        e.preventDefault();
        const betaKey = input("signupKey").value.trim();
        const username = input("signupUser").value.trim();
        const password = input("signupPass").value;
        setMsg("signupMsg", "Creating account…");
        try {
            const res = await S.api.signup(betaKey, username, password);
            if (res.ok) {
                setAuthTab(false);
                input("loginUser").value = res.username ?? username;
                setMsg("loginMsg", "Account created! You can log in now.", "ok");
                setMsg("signupMsg", "");
                input("loginPass").focus();
            }
            else {
                setMsg("signupMsg", res.message ?? "Sign up failed.", "bad");
            }
        }
        catch (err) {
            setMsg("signupMsg", "Sign up failed: " + errText(err), "bad");
        }
    });
    $("acctBtn").addEventListener("click", () => setAcctMenu($("acctMenu").classList.contains("hidden")));
    document.addEventListener("click", (e) => {
        if (!$("acctWrap").contains(e.target))
            setAcctMenu(false);
    });
    $("acctMenu").addEventListener("keydown", (e) => {
        if (e.key === "Escape") {
            setAcctMenu(false);
            $("acctBtn").focus();
        }
    });
    $("logoutBtn").addEventListener("click", () => {
        setAcctMenu(false);
        S.username = "";
        show("rail", false);
        show("acctWrap", false);
        setMsg("loginMsg", "");
        input("loginPass").value = "";
        go("login");
        startLoginStatus();
        void restoreRemembered();
    });
}
function enterApp(username) {
    S.username = username;
    $("whoami").textContent = username;
    $("acctInitial").textContent = username.slice(0, 1) || "?";
    show("rail", true);
    show("acctWrap", true);
    go("play");
    renderServers();
    // Reads the hosted instance, so "My hosted server" is in the list straight away.
    void pollHostStatus();
    // Fetched here: the panel is on screen from now on, and a logout/login gets fresh news.
    void loadNews();
}
// ---------- updates ----------
// Two modes, chosen by main (LiveUpdateView.selfUpdate): "background" (installed build: main
// downloads, the notice offers Restart now / Later) and "manual" (dev or repo checkout:
// checkForUpdate, then Update now -> applyUpdate). The game notice works the same in both.
let liveSelfUpdate = "manual";
function renderLiveUpdate(view) {
    liveSelfUpdate = view.selfUpdate;
    if (view.game) {
        $("gameUpdateTitle").textContent = view.game.title;
        $("gameUpdateNote").textContent = view.game.note;
        show("gameUpdateBanner", true);
    }
    else {
        show("gameUpdateBanner", false);
    }
    if (view.selfUpdate !== "background")
        return;
    const launcher = view.launcher;
    if (!launcher) {
        show("updateBanner", false);
        return;
    }
    $("updateTitle").textContent = launcher.title;
    $("updateNotes").textContent = launcher.note;
    const now = button("updateNow");
    now.textContent = "Restart now";
    now.disabled = !launcher.restartEnabled;
    now.title = launcher.restartTooltip;
    $("updateActions").title = launcher.restartTooltip;
    $("updateLater").textContent = "Later";
    show("updateBanner", true);
}
async function startUpdates() {
    let view;
    try {
        view = await S.api.liveUpdateState();
    }
    catch {
        return;
    }
    renderLiveUpdate(view);
    if (view.selfUpdate === "manual")
        await checkUpdatesOnStartup();
}
async function checkUpdatesOnStartup() {
    let result = null;
    try {
        result = await S.api.checkForUpdate();
    }
    catch {
        return; // offline or disabled: never nag
    }
    if (!result || !result.available)
        return;
    const m = result.manifest;
    $("updateTitle").textContent = result.required ? `Update ${m.version} required to play` : `Update available: ${m.version}`;
    $("updateNotes").textContent = m.notes || "";
    show("updateBanner", true);
}
async function restartForUpdate() {
    const now = button("updateNow");
    now.disabled = true;
    $("updateNotes").textContent = "Restarting to update…";
    try {
        const res = await S.api.liveUpdateRestart();
        if (res.ok)
            return; // the launcher closes and the installer reopens it
        renderLiveUpdate(await S.api.liveUpdateState());
        $("updateNotes").textContent = res.message;
    }
    catch (err) {
        now.disabled = false;
        $("updateNotes").textContent = "Update failed: " + errText(err);
    }
}
function wireUpdater() {
    S.api.onLiveUpdate(renderLiveUpdate);
    $("gameUpdateHide").addEventListener("click", () => {
        show("gameUpdateBanner", false);
        void S.api.liveUpdateDismiss("game");
    });
    $("updateLater").addEventListener("click", () => {
        // Dismiss only: a downloaded update stays on disk and is offered again next launch.
        show("updateBanner", false);
        if (liveSelfUpdate === "background")
            void S.api.liveUpdateDismiss("launcher");
    });
    S.api.onUpdateStatus((s) => {
        const text = {
            downloading: "Downloading update…",
            verifying: "Verifying download…",
            applying: "Applying update. The launcher will restart itself…",
        };
        const title = $("updateTitle");
        if (s.phase === "error")
            title.textContent = "Update failed: " + (s.message ?? "unknown error");
        else if (s.phase === "manual")
            title.textContent = s.message ?? "Please update manually.";
        else if (s.phase === "downloading" && s.message)
            title.textContent = `Downloading update… ${s.message}`;
        else
            title.textContent = text[s.phase] ?? "Updating…";
    });
    $("updateNow").addEventListener("click", async () => {
        if (liveSelfUpdate === "background")
            return restartForUpdate();
        const now = button("updateNow");
        now.disabled = true;
        $("updateTitle").textContent = "Starting update…";
        try {
            const res = await S.api.applyUpdate();
            // On success the app quits and relaunches; nothing more to show.
            if (!res.applied) {
                $("updateTitle").textContent = res.message ?? "Couldn't apply the update.";
                now.disabled = false;
            }
        }
        catch (err) {
            $("updateTitle").textContent = "Update failed: " + errText(err);
            now.disabled = false;
        }
    });
}
// ---------- test build ----------
/**
 * The side-by-side TEST launcher says so (window title, logo, version line) so nobody mistakes it
 * for the real one. It has no Host tab either, unlocked or not (ownerToolsView): hosting a server
 * is not part of what it is for, and with its own data root there is no server folder for it to
 * manage anyway.
 */
function markTestBuild() {
    if (!isTestBuild())
        return;
    document.title = "MonMMO Launcher Test";
    const mark = document.querySelector(".s-logo .wordmark");
    if (mark)
        mark.textContent = "MonMMO Test";
}
// ---------- boot ----------
function fatal(text) {
    setMsg("loginMsg", text, "bad");
}
// ---------- Dark Glass: a different background picture every launch ----------
const BG_COUNT = 11;
function pickBackground(params) {
    let n = Math.floor(Math.random() * BG_COUNT);
    try {
        const last = Number(localStorage.getItem("darkglass.lastBg"));
        if (BG_COUNT > 1 && n === last)
            n = (n + 1 + Math.floor(Math.random() * (BG_COUNT - 1))) % BG_COUNT;
        localStorage.setItem("darkglass.lastBg", String(n));
    }
    catch { /* storage off: plain random */ }
    if (params.has("bg"))
        n = Number(params.get("bg")) % BG_COUNT;
    document.getElementById("sArt")?.classList.add("bg-" + n);
}
async function boot() {
    const params = new URLSearchParams(location.search);
    pickBackground(params);
    const mock = params.has("mock") && !window.launcherAPI;
    if (mock) {
        const m = await import("./mock.js");
        m.installMock(params);
    }
    if (!window.launcherAPI) {
        fatal("The launcher bridge is missing. Open index.html?mock to preview the interface in a browser.");
        return;
    }
    S.api = window.launcherAPI;
    nav.go = go;
    markTestBuild();
    applyOwnerTools();
    window.addEventListener("monmmo-owner-tools", applyOwnerTools);
    wireTitlebar();
    wireDialog();
    go("login");
    try {
        $("appVersion").textContent = "Launcher " + (await S.api.getVersion()) + (isTestBuild() ? " (Test build)" : "");
    }
    catch {
        $("appVersion").textContent = isTestBuild() ? "Launcher (Test build)" : "Launcher";
    }
    try {
        S.config = await S.api.getConfig();
    }
    catch (err) {
        // Same stop as the Electron interface without a config, but said on screen.
        fatal("Could not read the launcher settings: " + errText(err));
        return;
    }
    wireAuth();
    wireRail();
    $("modsRefresh").addEventListener("click", () => void loadMods(true));
    wirePatchUpdate();
    wirePatchNews();
    wireServers();
    wirePlay();
    wireFiles();
    wireHost();
    wireSettings();
    wireExtras();
    wireUpdater();
    wireReport();
    wireNews();
    wireLoginExtras();
    try {
        const ver = $("appVersion").textContent.replace(/^Launcher\s*/, "Launcher v");
        $("loginSub").textContent = "Patched Client • " + ver;
        $("hdrSub").textContent = ver + " • Closed Beta";
    }
    catch { /* keep the plain subtitle */ }
    startLoginStatus();
    void loadLoginNews();
    const autoLogin = await restoreRemembered();
    if (autoLogin && !(mock && params.get("view"))) {
        setMsg("loginMsg", "Auto-login…");
        $("loginForm").requestSubmit();
    }
    void startUpdates();
    void checkForPatchUpdate(true);
    if (mock && params.get("view") && params.get("view") !== "login") {
        enterApp(S.config.rememberedUsername || "ben");
        go(params.get("view"));
        const sub = params.get("subtab");
        if (sub)
            document.querySelector(`#srvSubtabs [data-subtab="${CSS.escape(sub)}"]`)?.click();
        if (sub)
            setTimeout(() => $("srvSubtabs").scrollIntoView({ block: "start" }), 300);
    }
    if (mock && params.has("signup"))
        setAuthTab(true);
}
void boot();

// ---------- Dark Glass updater bridge (patch update, mods, patch news) ----------
// The page cannot write files or reach darkglass.nl, so the Dark Glass Updater (started by the desktop shortcut or by
// Launch-DarkGlass-Launcher.bat) answers on 127.0.0.1 while the launcher is open. *.localhost is loopback and the
// launcher's content policy allows it. Every call retries quietly before it reports that the updater is unreachable.
const MODS_URL = "http://dg.localhost:47613";
const BRIDGE_GAPS = [1000, 1300, 1700]; // 3 retries over about 4 seconds
const sleep = (ms) => new Promise((resolve) => setTimeout(resolve, ms));
const UNREACHABLE = "The Dark Glass updater is not running (nothing answers on port 47613). Close the launcher and open it again with the MonMMO Dark Glass desktop shortcut or Launch-DarkGlass-Launcher.bat.";
const OLD_UPDATER = "The installed Dark Glass updater is older than this launcher. Run the newest Dark Glass patcher once to update it.";
/** One call to the bridge: the parsed JSON, or a thrown error when the updater cannot be reached after the retries. */
async function bridge(path, method = "GET", gaps = BRIDGE_GAPS) {
    let last = null;
    for (let i = 0; i <= gaps.length; i++) {
        try {
            const res = await fetch(MODS_URL + path, { method, cache: "no-store" });
            try {
                const data = await res.json();
                if (data && data.ok === false && data.error === "not found")
                    data.error = OLD_UPDATER;
                return data;
            }
            catch {
                return { ok: false, error: "The updater gave an unexpected answer (HTTP " + res.status + ")." };
            }
        }
        catch (err) {
            last = err;
            if (i < gaps.length)
                await sleep(gaps[i]);
        }
    }
    throw last ?? new Error("unreachable");
}
function setPatchStatus(text) {
    const el = $("patchUpdateStatus");
    if (el) {
        el.textContent = text;
        show("patchUpdateStatus", !!text);
    }
    if (document.body.classList.contains("route-settings"))
        setMsg("settingsMsg", text);
}
let patchUpdating = false;
/** silent: only the banner (at start-up). Pressed by hand (silent=false) it also installs a newer patch right away. */
async function checkForPatchUpdate(silent = false) {
    if (patchUpdating)
        return;
    if (!silent)
        setPatchStatus("Checking for patch update…");
    let data;
    try {
        data = await bridge("/patch/check", "GET", silent ? [1500, 2500, 4000] : BRIDGE_GAPS);
    }
    catch {
        if (!silent)
            setPatchStatus(UNREACHABLE);
        return;
    }
    if (!data.ok) {
        if (!silent)
            setPatchStatus(data.offline ? "Could not reach darkglass.nl to check for a patch. You are on v" + (data.installed ?? "?") + "." : (data.error ?? "Could not check for a patch."));
        return;
    }
    const have = data.installed ? "v" + data.installed : "an unknown version";
    if (data.available) {
        $("patchUpdateTitle").textContent = `Update available: v${data.latest} (you have ${have})`;
        $("patchUpdateNotes").textContent = "Update now?";
        $("patchUpdateNow").disabled = false;
        show("patchUpdateBanner", true);
        if (!silent) {
            setPatchStatus(`Update available: v${data.latest} (you have ${have}).`);
            void applyPatchUpdate(data.latest);
        }
        return;
    }
    show("patchUpdateBanner", false);
    if (!silent) {
        setPatchStatus(data.reason === "client_mismatch"
            ? `You are on v${data.installed}. The newest patch (v${data.latest}) is built for MonMMO ${data.latest_client}, this PC has ${data.client}.`
            : `You are on the latest (v${data.installed ?? data.latest}).`);
    }
}
async function applyPatchUpdate(version) {
    if (patchUpdating)
        return;
    patchUpdating = true;
    const now = button("patchUpdateNow");
    now.disabled = true;
    show("patchUpdateBanner", true);
    $("patchUpdateTitle").textContent = "Updating Dark Glass" + (version ? " to v" + version : "");
    $("patchUpdateNotes").textContent = "Starting…";
    const say = (text) => {
        $("patchUpdateNotes").textContent = text;
        setPatchStatus(text);
    };
    try {
        const r = await bridge("/patch/update", "POST");
        if (!r.ok) {
            say(r.error ?? "The update could not start.");
            now.disabled = false;
            patchUpdating = false;
            return;
        }
        let seen = 0;
        for (let guard = 0; guard < 6000; guard++) {
            await sleep(700);
            let s;
            try {
                s = await bridge("/status", "GET", [300, 600]);
            }
            catch {
                // The launcher is replaced as the last step, so losing the updater now means it is restarting.
                say(seen >= 90 ? "Update installed. The launcher restarts now…" : "Lost contact with the updater. Reopen the launcher with the MonMMO Dark Glass shortcut and check again.");
                break;
            }
            const p = s.patch ?? {};
            if (p.progress > seen)
                seen = p.progress;
            if (p.error) {
                say("Update failed: " + p.error);
                now.disabled = false;
                break;
            }
            if (p.done) {
                say(`Updated to v${p.version}. The launcher restarts in a moment…`);
                break;
            }
            say(`${p.progress ?? 0}%  ${p.text ?? ""}`);
        }
    }
    catch {
        say(UNREACHABLE);
        now.disabled = false;
    }
    patchUpdating = false;
}
function wirePatchUpdate() {
    $("checkPatchUpdateBtn")?.addEventListener("click", () => void checkForPatchUpdate(false));
    $("settingsCheckPatchBtn")?.addEventListener("click", () => void checkForPatchUpdate(false));
    $("patchUpdateNow")?.addEventListener("click", () => void applyPatchUpdate());
    $("patchUpdateLater")?.addEventListener("click", () => show("patchUpdateBanner", false));
}
// ---------- mods (Dark Glass) ----------
let modsPoll = null;
function mb(bytes) {
    return Math.max(1, Math.round(bytes / (1024 * 1024)));
}
function modCard(mod, job) {
    const busyHere = job.busy && job.id === mod.id;
    const on = mod.installed;
    const card = h("div", { class: "card set extra-card mod-card" + (on ? " mod-on" : "") });
    card.append(h("div", { class: "mod-head" }, h("h2", { text: mod.name }), h("span", { class: "mod-state" + (on ? " on" : ""), text: on ? "On" : "Off" })));
    const fetchNote = mod.source === "server" && !mod.cached && !on && mod.size > 0 ? ` First time: ${mb(mod.size)} MB download.` : "";
    card.append(h("p", { text: (mod.summary ?? "") + fetchNote }));
    const actions = h("div", { class: "actions" });
    const b = h("button", { class: on ? "btn-o" : "btn-s", text: busyHere ? (job.state === "on" ? "Turning on\u2026" : "Turning off\u2026") : on ? "Turn off" : "Turn on", attrs: { type: "button" } });
    b.disabled = job.busy;
    b.addEventListener("click", () => void setMod(mod, on ? "off" : "on"));
    actions.append(b);
    card.append(actions);
    if (busyHere) {
        const bar = h("div", { class: "bar", attrs: { role: "progressbar", "aria-label": mod.name } }, h("i"), h("span", { text: (job.log ?? []).slice(-1)[0] ?? "" }));
        setBar(bar, job.progress > 0 ? job.progress : null);
        card.append(bar);
    }
    return card;
}
function renderMods(state) {
    const box = $("modsCards");
    box.textContent = "";
    const job = state.job ?? {};
    for (const mod of state.mods ?? [])
        box.append(modCard(mod, job));
    if (job.busy)
        setMsg("modsMsg", "Switching a mod. Keep the launcher open until it is done.");
    else if (job.error)
        setMsg("modsMsg", "That did not work: " + job.error, "bad");
    else if (job.gameRunning)
        setMsg("modsMsg", "Close MonMMO to switch mods.");
    else if ((state.mods ?? []).length === 0)
        setMsg("modsMsg", state.note ?? "No mods are available yet.");
    else
        setMsg("modsMsg", state.offline ? "Offline: showing the saved list. Changes apply the next time you start MonMMO." : "Changes apply the next time you start MonMMO.");
}
let modsLoading = false;
/** refresh: ask the updater to look at darkglass.nl again, not at its short memory. */
async function loadMods(refresh = false) {
    if (modsPoll) {
        clearTimeout(modsPoll);
        modsPoll = null;
    }
    if (modsLoading)
        return;
    modsLoading = true;
    const refreshBtn = $("modsRefresh");
    refreshBtn.disabled = true;
    const hadCards = $("modsCards").childElementCount > 0;
    if (!hadCards || refresh)
        setMsg("modsMsg", "Looking for the mod switcher…");
    try {
        let state;
        try {
            state = await bridge("/mods" + (refresh ? "?refresh=1" : ""));
        }
        catch {
            $("modsCards").textContent = "";
            setMsg("modsMsg", UNREACHABLE + " Then press Refresh.", "bad");
            return;
        }
        if (!state.ok) {
            $("modsCards").textContent = "";
            setMsg("modsMsg", state.error ?? "Mods are not available.", "bad");
            return;
        }
        renderMods(state);
        if (state.job?.busy && document.body.classList.contains("route-mods"))
            modsPoll = setTimeout(() => void loadMods(), 1500);
    }
    finally {
        modsLoading = false;
        refreshBtn.disabled = false;
    }
}
async function setMod(mod, state) {
    try {
        const r = await bridge(`/mods/set?id=${encodeURIComponent(mod.id)}&state=${state}`, "POST", [500, 1000]);
        if (!r.ok)
            setMsg("modsMsg", r.error ?? "That did not work.", "bad");
    }
    catch (err) {
        setMsg("modsMsg", "Could not reach the mod switcher: " + errText(err), "bad");
    }
    void loadMods();
}
// ---------- patch news (side panel next to News and Client output) ----------
const PATCH_NEWS_KEY = "dgPatchNews";
/** Inline **bold**, `code` and [text](link) (link text only, nothing is opened). Built with DOM nodes, never HTML. */
function mdInline(text) {
    const out = [];
    for (const part of text.split(/(\*\*[^*]+\*\*|`[^`]+`|\[[^\]]+\]\([^)]*\))/)) {
        if (!part)
            continue;
        if (part.startsWith("**") && part.endsWith("**") && part.length > 4)
            out.push(h("strong", { text: part.slice(2, -2) }));
        else if (part.startsWith("`") && part.endsWith("`") && part.length > 2)
            out.push(h("code", { text: part.slice(1, -1) }));
        else if (part.startsWith("[") && part.includes("]("))
            out.push(document.createTextNode(part.slice(1, part.indexOf("]("))));
        else
            out.push(document.createTextNode(part));
    }
    return out;
}
function renderMarkdown(md) {
    const root = h("div", { class: "pn-md" });
    let list = null;
    let para = [];
    const flushPara = () => {
        if (para.length)
            root.append(h("p", {}, ...mdInline(para.join(" "))));
        para = [];
    };
    for (const raw of md.replace(/\r/g, "").split("\n")) {
        const line = raw.trimEnd();
        const heading = /^(#{1,6})\s+(.*)$/.exec(line);
        const bullet = /^\s*[-*]\s+(.*)$/.exec(line);
        if (heading) {
            flushPara();
            list = null;
            root.append(h(heading[1].length <= 1 ? "h3" : "h4", {}, ...mdInline(heading[2])));
        }
        else if (bullet) {
            flushPara();
            if (!list) {
                list = h("ul");
                root.append(list);
            }
            list.append(h("li", {}, ...mdInline(bullet[1])));
        }
        else if (line.trim() === "") {
            flushPara();
            list = null;
        }
        else {
            list = null;
            para.push(line.trim());
        }
    }
    flushPara();
    return root;
}
function dateOnly(iso) {
    return iso ? String(iso).slice(0, 10) : "";
}
function renderPatchNews(d, note) {
    const head = $("patchNewsHead");
    const body = $("patchNewsBody");
    head.textContent = "";
    body.textContent = "";
    head.append(h("strong", { text: "Patch v" + d.latest }));
    const when = dateOnly(d.published);
    if (when)
        head.append(h("span", { class: "sub", text: " · " + when }));
    if (d.installed)
        head.append(h("span", { class: "sub", text: d.installed === d.latest ? " · installed" : " · you have v" + d.installed }));
    if (note)
        head.append(h("div", { class: "sub", text: note }));
    body.append(d.notes ? renderMarkdown(d.notes) : h("p", { class: "sub", text: "No release notes were published for this patch." }));
}
let patchNewsLoading = false;
async function loadPatchNews() {
    if (patchNewsLoading)
        return;
    patchNewsLoading = true;
    const body = $("patchNewsBody");
    let saved = null;
    try {
        saved = JSON.parse(localStorage.getItem(PATCH_NEWS_KEY) ?? "null");
    }
    catch { /* no saved copy */ }
    if (saved)
        renderPatchNews(saved, "Saved copy, refreshing…");
    else {
        $("patchNewsHead").textContent = "";
        body.textContent = "Loading patch news…";
    }
    try {
        const d = await bridge("/patch/news", "GET", [800, 1500, 2000]);
        if (d.ok) {
            const keep = { latest: d.latest, published: d.published, notes: d.notes, installed: d.installed };
            try {
                localStorage.setItem(PATCH_NEWS_KEY, JSON.stringify(keep));
            }
            catch { /* storage full or blocked */ }
            renderPatchNews(keep, d.cached ? "Offline: showing the last copy that was downloaded." : "");
        }
        else if (!saved) {
            $("patchNewsHead").textContent = "";
            body.textContent = "";
            body.append(h("p", { class: "sub", text: "Patch news needs a connection to darkglass.nl and there is no saved copy yet. Try again when you are online." }));
        }
        else
            renderPatchNews(saved, "Offline: showing the last copy that was downloaded.");
    }
    catch {
        if (!saved) {
            $("patchNewsHead").textContent = "";
            body.textContent = "";
            body.append(h("p", { class: "sub", text: UNREACHABLE }));
        }
        else
            renderPatchNews(saved, "The updater is not running: showing the last saved copy.");
    }
    patchNewsLoading = false;
}
function wirePatchNews() {
    const tab = $("sidePatchTab");
    const others = ["sideNewsTab", "sideOutputTab"];
    const select = (on) => {
        tab.classList.toggle("on", on);
        tab.setAttribute("aria-selected", String(on));
        show("sidePatch", on);
        if (on) {
            for (const id of others) {
                $(id).classList.remove("on");
                $(id).setAttribute("aria-selected", "false");
            }
            show("sideNews", false);
            show("sideOutput", false);
            show("allNews", false);
            void loadPatchNews();
        }
    };
    tab.addEventListener("click", () => select(true));
    // The News / Client output tabs (play.js) show their own panel; this tab steps aside when they do.
    for (const id of others)
        $(id).addEventListener("click", () => select(false));
    const watch = new MutationObserver(() => {
        if (!$("sidePatch").classList.contains("hidden") && (!$("sideNews").classList.contains("hidden") || !$("sideOutput").classList.contains("hidden")))
            select(false);
    });
    watch.observe($("sideNews"), { attributes: true, attributeFilter: ["class"] });
    watch.observe($("sideOutput"), { attributes: true, attributeFilter: ["class"] });
}
