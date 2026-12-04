package inventory;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.Scanner;
import java.io.File;
import java.io.FileInputStream;
import java.io.FileOutputStream;
import java.io.ObjectInputStream;
import java.io.ObjectOutputStream;

public class Game {

    private static Room currentRoom;
    private static boolean metFischbach = false;

    public static ArrayList<Items> item = new ArrayList<>();
    public static HashMap<String, String> roomDescription = new HashMap<>();

    public static void printFile() {
        try {
            Scanner fileScan = new Scanner(new File("roomDescriptions.txt"));

            while (fileScan.hasNextLine()) {
                String name = fileScan.nextLine();
                String description = "";

                while (fileScan.hasNextLine()) {
                    String line = fileScan.nextLine();

                    if (line.equals("#")) {
                        break;
                    }

                    description += line + "\n";
                }

                roomDescription.put(name, description);
            }

            fileScan.close();

        } catch (Exception ex) {
            ex.printStackTrace();
        }
    }

    public static void openItem(String n) {

        Items i = currentRoom.getItems(n);

        if (i == null) {

            print("This item is not in the room.");

        } else if (currentRoom.getNPC() != null) {

            currentRoom.getNPC().kickOut("open", n);

        } else {

            i.open();
        }
    }

    public static void closeItem(String n) {
        Items i = currentRoom.getItems(n);

        if (i == null) {
            print("This item is not in the room.");
        } else {
            i.close();
        }
    }
    public static void help() {

        try {
            Scanner fileScan = new Scanner(new File("walkthrough.txt"));

            while (fileScan.hasNextLine()) {
                print(fileScan.nextLine());
            }

            fileScan.close();

        } catch (Exception ex) {
            print("Unable to display the walkthrough.");
            ex.printStackTrace();
        }
    }

    public static void readItem(String n) {
        for (Items i : item) {
            if (i.getName().equals(n)) {
                i.read();
                return;
            }
        }

        print("You do not have this item.");
    }

    public static void talkNPC(String n) {
        NPC npc = currentRoom.getNPC(n);

        if (npc == null) {
            print("This person is not in the room.");
        } else {
            npc.talk();
        }
    }

    public static void distract(String n) {

        NPC npc = currentRoom.getNPC(n);

        if (npc == null) {
            print("This person is not in the room.");
        } else {
            npc.distract();
        }
    }

    public static void offerHelp(String n) {

        NPC npc = currentRoom.getNPC(n);

        if (npc == null) {
            print("This person is not in the room.");
        } else {
            npc.offerHelp();
        }
    }

    public static void giveItem(String itemName, String npcName) {

        NPC npc = currentRoom.getNPC(npcName);

        if (npc == null) {

            print("This person is not in the room.");

        } else {

            for (Items i : item) {

                if (i.getName().equals(itemName)) {

                    npc.give(i);
                    return;
                }
            }

            print("You do not have this item.");
        }
    }

    public static void saveGame() {
        try {
            File saveFile = new File("save0.sav");
            saveFile.createNewFile();
            ObjectOutputStream outStream =
                    new ObjectOutputStream(new FileOutputStream(saveFile));

            outStream.writeObject(currentRoom);
            outStream.writeObject(Room.getRooms());
            outStream.writeObject(item);
            outStream.writeObject(roomDescription);
            outStream.writeBoolean(metFischbach);

            outStream.close();

            Game.print("you saved the game");

        } catch (Exception ex) {
            Game.print("Unable to save the game.");
            ex.printStackTrace();
        }
    }

    public static void loadGame() {
        try {
            File saveFile = new File("save0.sav");
            ObjectInputStream outStream =
                    new ObjectInputStream(new FileInputStream(saveFile));

            Room savedRoom = (Room) outStream.readObject();

            HashMap<String, Room> savedRooms =
                    (HashMap<String, Room>) outStream.readObject();

            ArrayList<Items> savedItems =
                    (ArrayList<Items>) outStream.readObject();

            HashMap<String, String> savedDescriptions =
                    (HashMap<String, String>) outStream.readObject();

            boolean savedMetFischbach = outStream.readBoolean();

            outStream.close();

            currentRoom = savedRoom;
            Room.rooms = savedRooms;
            item = savedItems;
            roomDescription = savedDescriptions;
            metFischbach = savedMetFischbach;

            Game.print("you loaded a game");

            print(currentRoom);

        } catch (Exception ex) {
            Game.print("Unable to load the game.");
            ex.printStackTrace();
        }
    }

    public static void startGame() {

        printFile();

        currentRoom = World.buildWorld();

        metFischbach = false;
        
        print("Type \"help\" for a walkthrough." + "\n");

        print(currentRoom);
        
        
    }

    public static void processCommand(String name) {

        String[] command = name.toLowerCase().split(" ");

        switch (command[0]) {

        case "east":
            move("east");
            break;
            
        case "help":
            help();
            break;

        case "west":
            move("west");
            break;

        case "north":
            move("north");
            break;

        case "south":
            move("south");
            break;

        case "up":
            move("up");
            break;

        case "down":
            move("down");
            break;

        case "save":
            saveGame();
            break;

        case "load":
            loadGame();
            break;

        case "open":
            if (command.length == 1) {
                print("Open what?");
            } else {
                openItem(command[1]);
            }
            break;

        case "close":
            if (command.length == 1) {
                print("Close what?");
            } else {
                closeItem(command[1]);
            }
            break;

        case "read":
            if (command.length == 1) {
                print("Read what?");
            } else {
                readItem(command[1]);
            }
            break;

        case "distract":

            if (command.length == 1) {
                print("Distract whom?");
            } else {
                distract(command[1]);
            }

            break;

        case "exit":
            print("Goodbye!");
            System.exit(0);
            break;

        case "take":

            if (command.length == 1) {
                print("Take what?");
            } else {
                takeItem(command[1]);
            }

            break;
        
        case "go":

            if (command.length == 2) {
                move(command[1]);
            } else {
                print("Go where?");
            }

            break;

        case "talk":

            if (command.length == 1) {
                print("Talk to who?");
            } else if (command[1].equals("to") && command.length > 2) {
                talkNPC(command[2]);
            } else {
                talkNPC(command[1]);
            }

            break;

        case "offer":

            if (command.length == 4 &&
                command[1].equals("help") &&
                command[2].equals("to")) {

                offerHelp(command[3]);

            } else {
                print("Offer help to whom?");
            }

            break;

        case "give":

            if (command.length == 4 &&
                command[2].equals("to")) {

                giveItem(command[1], command[3]);

            } else {

                print("Give what to whom?");
            }

            break;

        case "use":

            if (command.length == 1) {
                print("Use what?");
            } else {
                String itemName = command[1];

                if (itemName.equals("the") && command.length > 2) {
                    itemName = command[2];
                }

                useItem(itemName);
            }

            break;

        default:
            print("Invalid command.");
        }

        updateInventoryDisplay();
    }

    public static void takeItem(String n) {

        if (currentRoom.getItems(n) == null) {

            print("This item is not in the room");

        } else if (currentRoom.getNPC() != null) {

            currentRoom.getNPC().kickOut("take", n);

        } else if (currentRoom.getItems(n).isHeavy()) {

            print("You cannot carry the " + n + " because it is too heavy");

        } else if (n.equals(currentRoom.getItems(n).toString())) {

            item.add(currentRoom.getItems(n));

            currentRoom.removeItems(n);

            print("You take the " + n + " and carry it with you");

        } else {

            print("There is no " + n + " here");
        }
    }

    public static void useItem(String n) {
        for (Items i : item) {
            if (i.getName().equals(n)) {
                i.useItem();
                return;
            }
        }

        print("You do not have this item.");
    }

    public static void Enterroom(String n) {

        if (currentRoom.getIslocked() == true) {

            Game.print("this room is locked you cannot enter");

        } else {

        }
    }

    public static void move(String s) {

        int z = 0;

        if (s.equals("east")) {
            z = 0;
        } else if (s.equals("west")) {
            z = 1;
        } else if (s.equals("north")) {
            z = 2;
        } else if (s.equals("south")) {
            z = 3;
        } else if (s.equals("up")) {
            z = 4;
        } else if (s.equals("down")) {
            z = 5;
        } else {
            print("That is not a valid direction.");
            return;
        }

        if (currentRoom.getExit(z) == null) {

            print("You can't go that way.");

        } else if (currentRoom.getExit(z).getIslocked() == true) {

            Game.print("this room is locked you cannot enter");

        } else {

            currentRoom = currentRoom.getExit(z);

            if (currentRoom.getName().equals("Fischbachs_office")
                    && !metFischbach
                    && currentRoom.getNPC("fischbach") != null) {

                metFischbach = true;

                currentRoom.getNPC("fischbach").talk();
            }

            print(currentRoom);
        }
    }

    public static void updateInventoryDisplay() {

        String[] inventory = new String[item.size()];

        for (int i = 0; i < inventory.length; i++) {

            inventory[i] = item.get(i).toString();
        }

        GameGUI.updateInventoryList(inventory);
    }

    public static void print(Object obj) {
        GameGUI.printToScreen(obj.toString());
    }

    public static Room getCurrentRoom() {

        return currentRoom;
    }
}