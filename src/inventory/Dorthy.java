package inventory;

public class Dorthy extends NPC {

    private boolean gaveAssignment = false;

    public Dorthy() {
        super("dorthy");
    }

    @Override
    public void talk() {

        if (!gaveAssignment) {

            say("Oh, hey! I didn't think anyone else was still here.");

            String[] responses = {
                "Professor Fischbach sent me for your assignment.",
                "Hey, what are you doing here so late?",
                "Dr. Fischbach says you can't stay here."
            };

            int option = getResponse(responses);

            switch (option) {

            case 1:

                say("Oh, really? Perfect timing! I just finished.");

                say("Could you take these papers to him for me?");

                Game.item.add(new Items("assignmentpapers", false));

                Game.print("Dorthy hands you a large pile of assignment papers.");

                gaveAssignment = true;

                break;

            case 2:

                say("I'm just getting my work done. I've been trying to finish this assignment all evening.");

                say("Hopefully, I'll get out of here before midnight.");

                break;

            case 3:

                say("Seriously? I'm almost finished, but I guess I have no choice.");

                Game.print("Dorthy packs up her belongings and leaves the classroom with her assignment.");

                Room room = Game.getCurrentRoom();

                room.setDescription(room.getDescription().replace(
                        "Dorthy is sitting at a desk working on her assignment.",
                        "Dorthy has packed up her belongings and left the classroom."));

                room.removeNPC("dorthy");

                break;

            default:

                say("What do you mean?");

                break;
            }

        } else {

            say("Didn't I already give you my assignment?");

            say("Please make sure Professor Fischbach gets it!");
        }
    }
}