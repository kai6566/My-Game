package inventory;

public class Yana extends NPC {

    private int convoNumber = 0;
    private boolean distracted = false;
    private boolean gavecard = false;

    public Yana() {
        super("yana");
    }

    @Override
    public void talk() {

        if (convoNumber == 0) {

            say("Oh, hello! Have you finished your Python assignment?");

            String[] responses = {
                "Yes, it was pretty easy.",
                "My code keeps giving me errors.",
                "Do you have an access card for the Control Room?"
            };

            int option = getResponse(responses);

            switch (option) {
            case 1:
                say("Good! Just make sure you didn't forget your indentation.");
                convoNumber = 1;
                break;

            case 2:
                say("Did you check your indentation? It's always the indentation.");
                convoNumber = 2;
                break;

            case 3:
                if (!gavecard) {

                    say("Of course! Here is my Control Room access card. Just make sure you don't break anything in there.");

                    Game.item.add(new ControlRoomAccessCard());

                    gavecard = true;

                } else {

                    say("Didn't I already give you that access card?");
                }
                break;
            }

        } else if (convoNumber == 1) {

            say("Next week we'll be working with dictionaries and lists. I hope you're ready.");

            String[] responses = {
                "I prefer Java.",
                "Python is easier.",
                "I haven't started the assignment."
            };

            int option = getResponse(responses);

            switch (option) {
            case 1:
                say("Well, at least Python doesn't make you write a whole class to print Hello World.");
                break;

            case 2:
                say("Exactly! That's what I've been trying to tell everyone.");
                break;

            case 3:
                say("Then why are you standing here talking to me?");
                break;
            }

            convoNumber = 0;

        } else if (convoNumber == 2) {

            say("Try reading the error message before rewriting the entire program.");
            convoNumber = 0;
        }
    }

    @Override
    public void distract() {

        if (!distracted) {

            Game.print("You run down the hallway and make a strange noise.");
            say("What on earth was that? Let me go check.");
            Game.print("Professor Yana rushes out of her office to investigate.");

            distracted = true;

            Room room = Game.getCurrentRoom();

            room.setDescription(room.getDescription().replace(
                    "Professor Yana is sitting at her desk grading Python assignments.",
                    "Yana is still looking for that strange noise you made."));

            room.removeNPC("yana");

        } else {

            say("I don't have time for this.");
        }
    }
}