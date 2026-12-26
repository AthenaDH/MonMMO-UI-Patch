package darkglass;

/** Where the Fight/Bag/Pokémon/Run buttons start. The "What will X do?" text sits left of them; when it is not drawn, the buttons take its place. */
public final class BattleMenu {
    public static boolean noPrompt;

    public static float promptWidth(float width) {
        return noPrompt ? -6f : width;
    }
}
