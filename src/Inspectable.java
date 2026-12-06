/**
 * A park facility that a staff member can inspect; it is closed while the inspection runs.
 * Anything that must be checked for safety honours this contract, whether or not it is an
 * attraction: a ride and a toilet share it, a show does not.
 * @author Yang Cao
 * @version 1.1
 */
public interface Inspectable {
    /** Has the given staff member inspect this facility, records the outcome and returns it. */
    String inspect(Staff inspector);
    /** Ends the inspection and re-opens the facility. */
    void finishInspection();
    /** Returns true when the facility is open to visitors. */
    boolean isOpen();
    /** Returns the outcome of the most recent inspection, or a message saying there has been none. */
    String getLastInspectionResult();
}
