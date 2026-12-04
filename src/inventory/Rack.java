package inventory;

public class Rack extends Items {

    private boolean isLocked;
    private boolean foundTool;

    public Rack() {
        super("rack", true);
        isLocked = true;
        foundTool = false;
    }

    @Override
    public void useItem() {
        isLocked = false;
    }

    @Override
    public void open() {

        if (isLocked) {

            Game.print("The rack is locked.");

        } else if (foundTool) {

            Game.print("There is nothing else inside the rack.");

        } else {

            Game.print("You opened the rack.");
            Game.print("Hidden between the network equipment, you found a strange tool.");

            Game.item.add(new Tool());

            foundTool = true;
        }
    }

    @Override
    public void close() {
        Game.print("You closed the rack.");
    }
}