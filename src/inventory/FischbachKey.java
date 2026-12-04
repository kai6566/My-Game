package inventory;

public class FischbachKey extends Items {

    private boolean usedKey;

    public FischbachKey() {
        super("fischbachkey", false);
        usedKey = false;
    }

    @Override
    public void useItem() {

        if (Game.getCurrentRoom().getName().equals("yanas_office")) {

            if (usedKey) {

                Game.print("You already unlocked Fischbach's office!");

            } else {

                Game.getCurrentRoom().getExit(0).setIslocked(false);

                usedKey = true;

                Game.print("You unlocked Fischbach's office!");
            }

        } else {

            Game.print("You cannot use this key here.");
        }
    }
}