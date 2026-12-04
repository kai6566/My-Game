package inventory;

import javax.swing.JOptionPane;
import java.io.Serializable;

public class NPC implements Serializable {

    private String name;

    public NPC(String n) {
        name = n;
    }

    public String getName() {
        return name;
    }

    public void setName(String n) {
        name = n;
    }

    public void distract() {
        Game.print(getName() + " ignores your attempt to distract them.");
    }

    public void say(String d) {

        Game.print(name.toUpperCase() + "\n" + d);

    }

    public void offerHelp() {
        Game.print(getName() + " doesn't need help right now.");
    }

    public void give(Items n) {
        Game.print(name + " dosent want the " + n);
    }

    public void kickOut(String action, String n) {

        Game.print("You try to " + action + " the " + n
                + " but " + getName()
                + " sees you and kicks you out.");

        if (Game.getCurrentRoom().getName().equals("yanas_office")) {

            Game.move("south");

        } else if (Game.getCurrentRoom().getName().equals("wests_office")) {

            Game.move("east");

        } else if (Game.getCurrentRoom().getName().equals("johns_office")) {

            Game.move("north");

        } else if (Game.getCurrentRoom().getName().equals("Fischbachs_office")) {

            Game.move("west");

        }
    }

    public void talk() {
        Game.print("you cant talk to" + name + "right now");
    }

    public int getResponse(String[] a) {

        for (int i = 0; i < a.length; i++) {
            Game.print(i + 1 + ") " + a[i] + "\n");
        }

        String input = JOptionPane.showInputDialog(null, "Choose an option:");

        return Integer.parseInt(input);
    }
}