/**
 * A park toilet that can be inspected and is closed while the inspection runs.
 * @author Yang Cao
 * @version 1.0
 */
public class Toilet implements Inspectable {

    private int id;
    private String name;
    private boolean open;

    /** Creates an open toilet with its identifier and name. */
    public Toilet(int id, String name) {
        this.id = id;
        this.name = name;
        this.open = true;
    }

    /** Returns the identifier. */
    public int getId() { return id; }
    /** Returns the name. */
    public String getName() { return name; }
    /** Returns true when the toilet is open to visitors. */
    @Override public boolean isOpen() { return open; }

    /** Has the given staff member inspect the toilet, which is closed while the inspection runs. */
    @Override
    public String inspect(Staff inspector) {
        this.open = false;
        String outcome = "[INSPECT] " + inspector.getName() + " inspected toilet " + name
                + " (" + id + "); open during the inspection? " + this.open;
        System.out.println(outcome);
        return outcome;
    }

    /** Ends the inspection and re-opens the toilet. */
    @Override
    public void finishInspection() {
        this.open = true;
        System.out.println("[INSPECT] Toilet " + name + " is open again after the inspection.");
    }

    /** Returns the toilet in a readable form. */
    @Override
    public String toString() {
        return "Toilet[id=" + id + ", name=" + name + ", open=" + open + "]";
    }
}
