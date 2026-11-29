/**
 * A ride that needs an operator and at least one waiting visitor to complete a cycle.
 * @author Yang Cao
 * @version 1.0
 */
public class Ride extends Attraction implements Inspectable {

    /** Creates a ride with its identifier, name and seats per cycle. */
    public Ride(int id, String name, int capacity) { super(id, name, capacity); }

    /** Returns the kind of attraction. */
    @Override public String getType() { return "Ride"; }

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
        if (getQueue().isEmpty()) {
            System.out.println("[CYCLE] " + label + " REFUSED: nobody is waiting.");
            return;
        }
        System.out.println("[CYCLE] " + label + " starts with " + getQueue().size()
                + " visitor(s) waiting and " + getCapacity() + " seat(s) available.");
        int served = serveFromLine(getCapacity());
        System.out.println("[CYCLE] " + label + " finished: " + served
                + " visitor(s) served, cycle count is now " + getCycleCount() + ".");
    }

    /** Has the given staff member inspect the ride, which stays closed during the inspection. */
    @Override
    public String inspect(Staff inspector) {
        close();
        String outcome = "[INSPECT] " + inspector.getName() + " inspected ride " + getName()
                + " (" + getId() + "); open during the inspection? " + isOpen();
        System.out.println(outcome);
        return outcome;
    }

    /** Ends the inspection and re-opens the ride. */
    @Override
    public void finishInspection() {
        open();
        System.out.println("[INSPECT] Ride " + getName() + " is open again after the inspection.");
    }
}
