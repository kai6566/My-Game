package inventory;

public class Safe extends Items {

    private boolean isLocked;
    private boolean isOpen;
    private boolean foundKey;

    public Safe() {
        super("safe", true);
        isLocked = true;
        isOpen = false;
        foundKey = false;
    }

    @Override
    public void open() {

        if (isLocked) {

            for (Items i : Game.item) {

                if (i.getName().equals("randomcode")) {

                    isLocked = false;
                    Game.print("The random code unlocked the safe!");
                    break;
                }
            }
        }

        if (isLocked) {

            Game.print("The safe is locked. You need a code.");

        } else if (isOpen) {

            Game.print("The safe is already open.");

        } else {

            isOpen = true;
            Game.print("You opened the safe.");

            if (!foundKey) {

                ExitKey key = new ExitKey();
                Game.getCurrentRoom().addItem(key);

                foundKey = true;

                Game.print("You found an exit key inside the safe!");

            } else {

                Game.print("There is nothing else inside the safe.");
            }
        }
    }

    @Override
    public void close() {

        isOpen = false;
        Game.print("You closed the safe.");
    }
}