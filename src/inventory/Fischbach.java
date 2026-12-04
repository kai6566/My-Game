package inventory;

public class Fischbach extends NPC {

    private boolean missionStarted = false;
    private boolean missionCompleted = false;
    private boolean distracted = false;

    public Fischbach() {
        super("fischbach");
    }

    @Override
    public void talk() {

        if (!missionStarted) {

            say("How did you get the key to my office?");

            say("Actually, never mind. Since you're here, I have something you can do for me.");

            say("Dorthy is still working in Classroom 1, just south of my office.");

            say("Go collect her assignment and bring it back to me. I'll give you something useful in return.");

            missionStarted = true;

        } else if (!missionCompleted) {

            say("Why are you still here? Didn't I send you to collect Dorthy's assignment?");

            say("Those papers aren't going to walk themselves into my office!");

        } else {

            say("Thanks again for collecting those assignments. Don't forget to study for your next exam!");
        }
    }

    @Override
    public void give(Items n) {

        if (n.getName().equals("assignmentpapers") &&
                missionStarted && !missionCompleted) {

            say("Excellent! I've been waiting for these assignments.");

            Game.item.remove(n);

            Game.print("You handed Professor Fischbach the assignment papers.");

            say("As promised, here is a study sheet for your next exam.");

            say("You're the only student I'm giving this to, so keep it to yourself.");

            Game.item.add(new StudySheet());

            Game.print("Professor Fischbach gave you a study sheet.");

            missionCompleted = true;

        } else {

            say("I don't need that right now.");
        }
    }

    @Override
    public void distract() {

        if (!missionCompleted) {

            say("Whatever you're trying to do, it can wait until you bring me those assignments.");

            Game.print("Professor Fischbach ignores your distraction.");

        } else if (!distracted) {

            Game.print("You find a speaker lying around and play some New Jersey music down the hallway.");

            say("Wait a minute! Is that Jersey Club music?");

            say("Now that's what I'm talking about!");

            Game.print("Professor Fischbach runs down the hallway dancing.");

            distracted = true;

            Room room = Game.getCurrentRoom();

            room.setDescription(room.getDescription().replace(
                    "Professor Fischbach is sitting at his desk reviewing assignments.",
                    "Professor Fischbach is still dancing somewhere down the hallway."));

            room.removeNPC("fischbach");

        }
    }
}