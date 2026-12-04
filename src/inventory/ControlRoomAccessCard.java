package inventory;

public class ControlRoomAccessCard extends Items {

    private boolean usedCard;

    public ControlRoomAccessCard() {
        super("controlroomaccesscard", false);
        usedCard = false;
    }

    @Override
    public void useItem() {

        if (Game.getCurrentRoom().getName().equals("TV_studio")) {

            if (usedCard) {
                Game.print("You already unlocked the Control Room!");
            } else {
                Game.getCurrentRoom().getExit(1).setIslocked(false);
                usedCard = true;
                Game.print("You unlocked the Control Room using the access card!");
            }

        } else if (Game.getCurrentRoom().getName().equals("Lecture_hall")) {

            if (usedCard) {
                Game.print("You already unlocked the Control Room!");
            } else {
                Game.getCurrentRoom().getExit(2).setIslocked(false);
                usedCard = true;
                Game.print("You unlocked the Control Room using the access card!");
            }

        } else {
            Game.print("You cannot use the Control Room access card here.");
        }
    }
}