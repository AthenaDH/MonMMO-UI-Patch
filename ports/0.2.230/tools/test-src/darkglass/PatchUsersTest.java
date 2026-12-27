package darkglass;
/** Runs PatchUsers against a service: java -Ddarkglass.users.url=... darkglass.PatchUsersTest <name that is online>. */
public class PatchUsersTest {
    public String z = "TestMe" + System.nanoTime() % 1000;
    static void check(String w, boolean ok) { System.out.println((ok ? "PASS " : "FAIL ") + w); if (!ok) System.exit(1); }
    public static void main(String[] a) throws Exception {
        PatchUsersTest game = new PatchUsersTest();
        long t = System.nanoTime(); check("unknown at first", !PatchUsers.uses(a[0]) && !PatchUsers.uses("Nobody Here")); check("drawing never waits for the network", System.nanoTime() - t < 50_000_000L);
        Thread.sleep(2500); check("patch user found: " + a[0], PatchUsers.uses(a[0].toUpperCase())); check("others stay without tag", !PatchUsers.uses("Nobody Here"));
        PatchUsers.tick(game); check("own name counts at once", PatchUsers.uses(game.z)); Thread.sleep(2500);
        java.net.HttpURLConnection c = (java.net.HttpURLConnection) new java.net.URL(System.getProperty("darkglass.users.url")).openConnection(); c.setRequestProperty("User-Agent", "DarkGlass-PatchUsers/1"); c.setDoOutput(true); c.getOutputStream().write(("\n" + game.z).getBytes("UTF-8"));
        check("others can see my name", new String(c.getInputStream().readAllBytes(), "UTF-8").trim().equals(game.z));
        System.setProperty("darkglass.users.url", "http://127.0.0.1:9/"); PatchUsers.uses("Someone"); Thread.sleep(2500); check("service down: known tags stay, no error", PatchUsers.uses(a[0]) && !PatchUsers.uses("Someone"));
    }
}
