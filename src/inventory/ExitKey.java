package inventory;

public class ExitKey extends Items {

    public ExitKey() {
        super("exitkey", false);
    }

    @Override
    public void useItem() {

        if (Game.getCurrentRoom().getName().equals("lobby")) {

            Game.getCurrentRoom().getExit(3).setIslocked(false);

            Game.print("You unlocked the main entrance!");

            GameGUI.endGame();

        } else {

            Game.print("You cannot use the exit key here.");
        }
    }
}