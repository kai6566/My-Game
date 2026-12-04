package inventory;

import javax.swing.JOptionPane;

public class John extends NPC {
    private int convoNumber = 0;
    private int questionNumber = 1;
    private boolean gavekey = false;
    private boolean talkedToJohn = false;
    private boolean distracted = false;

    public John() {
        super("john");
    }

    @Override
    public void talk() {

        talkedToJohn = true;

        if (convoNumber == 0) {

            say("If you're here about the WiFi, I already restarted the switch three times.");

            String[] responses = {
                "What are you working on?",
                "Why are you still here?",
                "Do you have the key to Fischbach's office?"
            };

            int option = getResponse(responses);

            switch (option) {
            case 1:
                say("The DHCP server is acting up, the VLANs are misconfigured, and somebody plugged a switch into itself.");
                convoNumber = 1;
                break;

            case 2:
                say("I've been troubleshooting a computer for six hours. Turns out the monitor wasn't plugged in.");
                convoNumber = 2;
                break;

            case 3:
                say("Answer an assembly question and I might give you the key.");
                convoNumber = 3;
                break;
            }

        } else if (convoNumber == 1) {

            say("Something about the BIOS, subnet masks, DDR4 memory and a suspicious Ethernet cable.");

            String[] responses = {
                "Have you tried turning it off and on?",
                "That sounds complicated.",
                "Can I have Fischbach's office key?"
            };

            int option = getResponse(responses);

            switch (option) {
            case 1:
                say("Don't you think I've tried that?");
                convoNumber = 0;
                break;

            case 2:
                say("It's not complicated. My brain is just running on 512 megabytes of RAM.");
                convoNumber = 0;
                break;

            case 3:
                say("Fine. Answer an assembly question first.");
                convoNumber = 3;
                break;
            }

        } else if (convoNumber == 2) {

            say("I think my bloodstream is about 90 percent coffee at this point.");

            String[] responses = {
                "You should go home.",
                "You should get more coffee.",
                "Can I have Fischbach's office key?"
            };

            int option = getResponse(responses);

            switch (option) {
            case 1:
                say("Home? Is that a network drive?");
                convoNumber = 0;
                break;

            case 2:
                say("The coffee machine has stopped responding to ping requests.");
                convoNumber = 0;
                break;

            case 3:
                say("Answer an assembly question and I'll give it to you.");
                convoNumber = 3;
                break;
            }

        } else if (convoNumber == 3 && !gavekey) {

            if (questionNumber == 1) {

                say("Which register points to the top of the stack?");

                String answer = JOptionPane.showInputDialog(
                    "Which register points to the top of the stack?"
                );

                if (answer == null) {
                    return;
                }

                if (answer.trim().equalsIgnoreCase("rsp")) {
                    giveKey();
                } else {
                    say("Wrong. I'll give you another chance.");
                    questionNumber++;
                }

            } else if (questionNumber == 2) {

                say("Which register holds the return value of an integer function?");

                String answer = JOptionPane.showInputDialog(
                    "Which register holds the return value of an integer function?"
                );

                if (answer == null) {
                    return;
                }

                if (answer.trim().equalsIgnoreCase("rax")) {
                    giveKey();
                } else {
                    say("Seriously? My patience is running out of RAM.");
                    questionNumber++;
                }

            } else if (questionNumber == 3) {

                say("Last chance. Which instruction adds a value to the stack?");

                String answer = JOptionPane.showInputDialog(
                    "Which instruction adds a value to the stack?"
                );

                if (answer == null) {
                    return;
                }

                if (answer.trim().equalsIgnoreCase("push")) {
                    giveKey();
                } else {
                    say("Unbelievable. Three questions and you couldn't answer one.");
                    questionNumber++;
                }

            } else if (questionNumber > 3) {

                say("You're not worthy of this key.");
                convoNumber = 4;
            }

        } else if (convoNumber == 4) {

            say("You're not worthy of this key.");

            String[] responses = {
                "What are you working on now?",
                "Are you going home anytime soon?",
                "Have you fixed the network?"
            };

            int option = getResponse(responses);

            switch (option) {
            case 1:
                say("Trying to figure out why this motherboard smells like burnt toast.");
                break;

            case 2:
                say("I'll go home when the server stops making that weird noise.");
                break;

            case 3:
                say("The network is fine. It's the people using it that are the problem.");
                break;
            }

        } else if (gavekey) {

            say("I already gave you the key. Now leave me alone before I accidentally format myself.");

        }
    }

    public void giveKey() {

        if (!gavekey) {
            Game.item.add(new FischbachKey());
            gavekey = true;

            say("Correct! Here's the key. If you find my last functioning brain cell in there, bring it back.");
        }
    }

    @Override
    public void distract() {

        if (!talkedToJohn) {

            say("I'm busy right now.");

            Game.print("John ignores your attempt to distract him.");

        } else if (!distracted) {

            Game.print("You sneak into the server room and unplug an Ethernet cable.");

            Game.print("The internet suddenly goes down.");

            say("What?! The entire network is down again?");

            Game.print("John grabs his tools and rushes out to investigate.");

            distracted = true;

            Room room = Game.getCurrentRoom();

            room.setDescription(room.getDescription().replace(
                    "John is sitting at his desk surrounded by Ethernet cables and computer parts.",
                    "John is still in the server room trying to restore the network."));

            room.removeNPC("john");

        }
    }
}