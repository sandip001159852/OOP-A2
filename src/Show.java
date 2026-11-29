/**
 * A show that runs whenever an operator is present, even when nobody is waiting.
 * @author Yang Cao
 * @version 1.0
 */
public class Show extends Attraction implements Inspectable {

    /** Creates a show with its identifier, name and seats per cycle. */
    public Show(int id, String name, int capacity) { super(id, name, capacity); }

    /** Returns the kind of attraction. */
    @Override public String getType() { return "Show"; }

    /** Runs one cycle, going ahead even when the house is empty. */
    @Override
    public void runCycle() {
        String label = "Show " + getName() + " cycle " + (getCycleCount() + 1);
        if (!isOpen()) {
            System.out.println("[CYCLE] " + label + " REFUSED: the show is closed for inspection.");
            return;
        }
        if (getOperator() == null) {
            System.out.println("[CYCLE] " + label + " REFUSED: no operator is assigned.");
            return;
        }
        if (getQueue().isEmpty()) {
            System.out.println("[CYCLE] " + label + " starts with an empty house: nobody is waiting.");
        } else {
            System.out.println("[CYCLE] " + label + " starts with " + getQueue().size()
                    + " visitor(s) waiting and " + getCapacity() + " seat(s) available.");
        }
        int served = serveFromLine(getCapacity());
        System.out.println("[CYCLE] " + label + " finished: " + served
                + " visitor(s) served, cycle count is now " + getCycleCount() + ".");
    }

    /** Has the given staff member inspect the show, which stays closed during the inspection. */
    @Override
    public String inspect(Staff inspector) {
        close();
        String outcome = "[INSPECT] " + inspector.getName() + " inspected show " + getName()
                + " (" + getId() + "); open during the inspection? " + isOpen();
        System.out.println(outcome);
        return outcome;
    }

    /** Ends the inspection and re-opens the show. */
    @Override
    public void finishInspection() {
        open();
        System.out.println("[INSPECT] Show " + getName() + " is open again after the inspection.");
    }
}
