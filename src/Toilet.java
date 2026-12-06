/**
 * A park toilet that can be inspected and is closed while the inspection runs.
 * A toilet is a facility rather than an attraction, so it shares nothing with Ride and Show
 * beyond the Inspectable contract itself.
 * @author Yang Cao
 * @version 1.1
 */
public class Toilet implements Inspectable {

    private int id;
    private String name;
    private boolean open;
    private String lastInspection;

    /** Creates an open toilet with its identifier and name. */
    public Toilet(int id, String name) {
        this.id = id;
        this.name = name;
        this.open = true;
        this.lastInspection = "no inspection has been carried out yet";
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
        this.lastInspection = "[INSPECT] " + inspector.getName() + " inspected toilet " + name
                + " (" + id + ") and closed it; open during the inspection? " + this.open;
        System.out.println(this.lastInspection);
        return this.lastInspection;
    }

    /** Ends the inspection and re-opens the toilet. */
    @Override
    public void finishInspection() {
        this.open = true;
        System.out.println("[INSPECT] Toilet " + name + " is open again after the inspection.");
    }

    /** Returns the outcome of the most recent inspection. */
    @Override public String getLastInspectionResult() { return lastInspection; }

    /** Returns the toilet in a readable form. */
    @Override
    public String toString() {
        return "Toilet[id=" + id + ", name=" + name + ", open=" + open + "]";
    }
}
