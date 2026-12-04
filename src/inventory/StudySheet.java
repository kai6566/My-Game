package inventory;

public class StudySheet extends Items {

    private boolean foundCode = false;

    public StudySheet() {
        super("studysheet", false);
    }

    @Override
    public void read() {

        if (foundCode) {

            Game.print("You already found the code.");

        } else {

            Game.print("You read through the study sheet.");

            Game.print("You notice a random code written at the bottom of the page. labeled combinaation to safe");

            Game.item.add(new Items("randomcode", false));

            foundCode = true;
        }
    }
}