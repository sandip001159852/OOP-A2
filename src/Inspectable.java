/**
 * A park facility that a staff member can inspect; it is closed during the inspection.
 * @author Yang Cao
 * @version 1.0
 */
public interface Inspectable {
    /** Has the given staff member inspect this facility and returns the outcome. */
    String inspect(Staff inspector);
    /** Ends the inspection and re-opens the facility. */
    void finishInspection();
    /** Returns true when the facility is open to visitors. */
    boolean isOpen();
}
