/**
 * A ride that needs an operator and at least one waiting visitor to complete a cycle.
 * A ride must be inspected for technical reasons, so it is Inspectable: it records the
 * outcome of each inspection and stays closed until the inspection is finished.
 * @author Yang Cao
 * @version 1.1
 */
public class Ride extends Attraction implements Inspectable {

    private boolean open;
    private String lastInspection;

    /** Creates an open ride with its identifier, name and seats per cycle. */
    public Ride(int id, String name, int capacity) {
        super(id, name, capacity);
        this.open = true;
        this.lastInspection = "no inspection has been carried out yet";
    }

    /** Returns the kind of attraction. */
    @Override public String getType() { return "Ride"; }

    /** Returns true when the ride is open to visitors. */
    @Override public boolean isOpen() { return open; }

    /** Runs one cycle, refusing without an operator, without waiting visitors or while closed. */
    @Override
    public void runCycle() {
        String label = "Ride " + getName() + " cycle " + (getCycleCount() + 1);
        if (!isOpen()) {
            System.out.println("[CYCLE] " + label + " REFUSED: the ride is closed for inspection.");
            return;
        }
        if (getOperator() == null) {
            System.out.println("[CYCLE] " + label + " REFUSED: no operator is assigned.");
            return;
        }
        if (isQueueEmpty()) {
            System.out.println("[CYCLE] " + label + " REFUSED: nobody is waiting.");
            return;
        }
        System.out.println("[CYCLE] " + label + " starts with " + queueSize()
                + " visitor(s) waiting and " + getCapacity() + " seat(s) available.");
        int served = serveFromLine(getCapacity());
        System.out.println("[CYCLE] " + label + " finished: " + served
                + " visitor(s) served, cycle count is now " + getCycleCount() + ".");
    }

    /** Has the given staff member inspect the ride, which is closed while the inspection runs. */
    @Override
    public String inspect(Staff inspector) {
        this.open = false;
        this.lastInspection = "[INSPECT] " + inspector.getName() + " inspected ride " + getName()
                + " (" + getId() + ") and closed it; open during the inspection? " + isOpen();
        System.out.println(this.lastInspection);
        return this.lastInspection;
    }

    /** Ends the inspection and re-opens the ride. */
    @Override
    public void finishInspection() {
        this.open = true;
        System.out.println("[INSPECT] Ride " + getName() + " is open again after the inspection.");
    }

    /** Returns the outcome of the most recent inspection. */
    @Override public String getLastInspectionResult() { return lastInspection; }

    /** Adds the ride's open state when it is printed. */
    @Override protected String extraDetails() { return ", open=" + open; }
}
