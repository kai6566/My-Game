package inventory;

public class West extends NPC {

    private int convoNumber = 0;
    private boolean helped = false;

    public West() {
        super("west");
    }

    @Override
    public void talk() {

        if (convoNumber == 0) {

            say("I'm trying to grade assignments. What do you need?");

            String[] responses = {
                "How is the grading going?",
                "Why are you still here?",
                "Do you know how to get out of the building?"
            };

            int option = getResponse(responses);

            switch (option) {
            case 1:
                say("Someone submitted an assembly program that doesn't even assemble.");
                convoNumber = 1;
                break;

            case 2:
                say("Because apparently assignments don't grade themselves.");
                convoNumber = 2;
                break;

            case 3:
                say("I might, but I'm a little busy right now.");
                break;
            }

        } else if (convoNumber == 1) {

            say("Someone pushed RBP onto the stack and never popped it. Fantastic.");
            convoNumber = 0;

        } else if (convoNumber == 2) {

            say("If I see another segmentation fault tonight, I'm retiring.");
            convoNumber = 0;

        }
    }

    @Override
    public void offerHelp() {

        if (!helped) {

            say("That would actually be quite helpful.");

            Game.print("You help Professor West organize his assignments.");

            helped = true;

            say("Thanks for the help! Why are you here anyway?");

            String[] responses = {
                "I want to leave, but I can't get out of the building.",
                "Nothing, just hanging around."
            };

            int option = getResponse(responses);

            switch (option) {
            case 1:
                say("I believe the janitor has a spare key. You might want to find him.");
                break;

            case 2:
                say("Well, don't forget Lab 12 is due soon.");
                break;
            }

        } else {

            say("Thanks, but you've already helped enough.");
        }
    }
}