package inventory;

import java.io.Serializable;
import java.util.HashMap;

public class Room implements Serializable {

    private String name;
    private Room[] room;
    private boolean isLocked;
    private HashMap<String, Items> item;
    public static HashMap<String, Room> rooms = new HashMap<>();
    private NPC npc;

    // Constructor method - used to build an object
    public Room(String n) {
        name = n;
        room = new Room[6];
        item = new HashMap<>();
        rooms.put(name, this);
        isLocked = false;
    }

    // Get Methods
    public boolean getIslocked() {
        return isLocked;
    }

    public void setIslocked(boolean n) {
        isLocked = n;
    }

    public String getName() {
        return name;
    }

    public NPC getNPC(String n) {
        if (npc != null && npc.getName().equals(n)) {
            return npc;
        }
        return null;
    }

    public NPC getNPC() {
        return npc;
    }

    public void setNPC(NPC n) {
        npc = n;
    }

    public static HashMap<String, Room> getRooms() {
        return rooms;
    }

    public String getDescription() {
        return Game.roomDescription.get(name);
    }

    public Items getItems(String n) {
        return item.get(n);
    }

    // Set Methods
    public void setName(String n) {
        name = n;
    }

    public void setItems(Items i) {
        item.put(i.getName(), i);
    }

    public void removeNPC(String n) {

        if (npc != null && npc.getName().equals(n)) {
            npc = null;
        }
    }

    public void removeItems(String n) {

        item.remove(n);

        String description = getDescription();

        if (description == null) {
            return;
        }

        if (n.equals("addressbook")) {

            description = description.replace(
                    "An address book rests beside the computer.\n", "");

        } else if (n.equals("notebook")) {

            description = description.replace(
                    "A notebook rests on the desk.\n", "");

        } else if (n.equals("paper")) {

            description = description.replace(
                    "A sheet of paper lies beside the computer.\n", "");

        } else if (n.equals("deskkey")) {

            description = description.replace(
                    "A desk key rests near the edge of the desk.\n", "");

        } else if (n.equals("thumbdrive")) {

            description = description.replace(
                    "A small thumb drive rests on the desk.\n", "");

        } else if (n.equals("checklist")) {

            description = description.replace(
                    "A checklist rests on the production console.\n", "");

        } else if (n.equals("binder")) {

            description = description.replace(
                    "A binder rests on a table near the seating area.\n", "");

        } else if (n.equals("memo")) {

            description = description.replace(
                    "A memo is visible inside the desk drawer.\n", "");

        } else if (n.equals("exitkey")) {

            description = description.replace(
                    "An exit key is visible inside the equipment rack.\n", "");
        }

        setDescription(description);
    }

    public void setDescription(String d) {
        Game.roomDescription.put(name, d);
    }

    // Special Methods
    public String toString() {
        String s = name + "\n" + getDescription();

        return s;
    }

    public void addExit(Room z, int n) {
        room[n] = z;
    }

    public void addItem(Items i) {
        item.put(i.getName(), i);
    }

    public Room getExit(int n) {
        return room[n];
    }
}