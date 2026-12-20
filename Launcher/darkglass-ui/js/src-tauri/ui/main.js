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
    $("modsRefresh").addEventListener("click", () => void loadMods());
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

// ---------- mods (Dark Glass) ----------
// The page cannot write files, so the Dark Glass Updater (which the desktop shortcut starts) answers
// on 127.0.0.1 while the launcher is open and switches mods with the patcher's own install/remove.
const MODS_URL = "http://dg.localhost:47613"; // *.localhost is loopback; the launcher's policy allows *.localhost
let modsPoll = null;
async function modsGet(path) {
    const res = await fetch(MODS_URL + path, { cache: "no-store" });
    return res.json();
}
function modCard(mod, job) {
    const busyHere = job.busy && job.id === mod.id;
    const on = mod.installed;
    const card = h("div", { class: "card set extra-card mod-card" + (on ? " mod-on" : "") });
    card.append(h("div", { class: "mod-head" }, h("h2", { text: mod.name }), h("span", { class: "mod-state" + (on ? " on" : ""), text: on ? "On" : "Off" })));
    card.append(h("p", { text: mod.summary }));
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
    else
        setMsg("modsMsg", "Changes apply the next time you start MonMMO.");
}
async function loadMods() {
    if (modsPoll) {
        clearTimeout(modsPoll);
        modsPoll = null;
    }
    let state;
    try {
        state = await modsGet("/mods");
    }
    catch {
        $("modsCards").textContent = "";
        setMsg("modsMsg", "The mod switcher is not running. Close the launcher and open it again with the MonMMO Dark Glass desktop shortcut, then come back here.", "bad");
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
async function setMod(mod, state) {
    try {
        const res = await fetch(`${MODS_URL}/mods/set?id=${encodeURIComponent(mod.id)}&state=${state}`, { method: "POST", cache: "no-store" });
        const r = await res.json();
        if (!r.ok)
            setMsg("modsMsg", r.error ?? "That did not work.", "bad");
    }
    catch (err) {
        setMsg("modsMsg", "Could not reach the mod switcher: " + errText(err), "bad");
    }
    void loadMods();
}
