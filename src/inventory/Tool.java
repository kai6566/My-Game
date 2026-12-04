package inventory;

public class Tool extends Items {

    public Tool() {
        super("tool", false);
    }

    @Override
    public void useItem() {

        if (Game.getCurrentRoom().getName().equals("lobby")) {

            Game.getCurrentRoom().getExit(3).setIslocked(false);

            Game.print("Using the strange tool, you unlocked the main entrance!");

            GameGUI.endGame();

        } else {

            Game.print("You don't see any way to use the tool here.");
        }
    }
}