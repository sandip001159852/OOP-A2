/**
 * A show that runs whenever an operator is present, even when nobody is waiting.
 * A show is just performers on a stage and does not need to be inspected, so unlike a
 * ride it does not honour the Inspectable contract and can never be closed for inspection.
 * @author Yang Cao
 * @version 1.1
 */
public class Show extends Attraction {

    /** Creates a show with its identifier, name and seats per cycle. */
    public Show(int id, String name, int capacity) { super(id, name, capacity); }

    /** Returns the kind of attraction. */
    @Override public String getType() { return "Show"; }

    /** Runs one cycle, going ahead even when the house is empty. */
    @Override
    public void runCycle() {
        String label = "Show " + getName() + " cycle " + (getCycleCount() + 1);
        if (getOperator() == null) {
            System.out.println("[CYCLE] " + label + " REFUSED: no operator is assigned.");
            return;
        }
        if (isQueueEmpty()) {
            System.out.println("[CYCLE] " + label + " starts with an empty house: nobody is waiting.");
        } else {
            System.out.println("[CYCLE] " + label + " starts with " + queueSize()
                    + " visitor(s) waiting and " + getCapacity() + " seat(s) available.");
        }
        int served = serveFromLine(getCapacity());
        System.out.println("[CYCLE] " + label + " finished: " + served
                + " visitor(s) served, cycle count is now " + getCycleCount() + ".");
    }
}
