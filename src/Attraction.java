import java.util.ArrayList;
import java.util.Collections;
import java.util.LinkedList;
import java.util.List;
import java.util.Queue;

/**
 * Abstract base for anything in the park that serves visitors in cycles.
 * It owns the waiting line, the visit history, the operator and the cycle count.
 *
 * <p>The waiting line is a {@code Queue} backed by a {@code LinkedList}: visitors are served
 * strictly in the order they arrived, and a queue makes that rule part of the data structure
 * rather than something every caller has to remember. {@code LinkedList} adds and removes at
 * both ends in constant time, so taking the next visitor from the front never has to shift the
 * rest of the line along, and it imposes no ordering or uniqueness of its own.</p>
 *
 * @author Yang Cao
 * @version 1.2
 */
public abstract class Attraction {

    private int id;
    private String name;
    private int capacity;
    private int cycleCount;
    private Staff operator;
    private Queue<Visitor> queue;
    private List<Visitor> history;

    /** Creates an attraction with its identifier, name and seats per cycle. */
    public Attraction(int id, String name, int capacity) {
        this.id = id;
        this.name = name;
        this.capacity = capacity;
        this.cycleCount = 0;
        this.queue = new LinkedList<Visitor>();
        this.history = new ArrayList<Visitor>();
    }

    /** Returns the identifier. */
    public int getId() { return id; }
    /** Returns the name. */
    public String getName() { return name; }
    /** Returns the seats offered per cycle. */
    public int getCapacity() { return capacity; }
    /** Returns how many cycles have been completed. */
    public int getCycleCount() { return cycleCount; }
    /** Returns the staff member operating this attraction, or null when there is none. */
    public Staff getOperator() { return operator; }

    /** Returns how many visitors are waiting. */
    public int queueSize() { return queue.size(); }
    /** Returns true when nobody is waiting. */
    public boolean isQueueEmpty() { return queue.isEmpty(); }
    /** Returns a copy of the waiting line, in arrival order, so the caller cannot alter ours. */
    public List<Visitor> queueSnapshot() { return new ArrayList<Visitor>(queue); }

    /** Returns how many visits have been recorded. */
    public int historySize() { return history.size(); }
    /** Returns a copy of the history in the order the visits were recorded. */
    public List<Visitor> historySnapshot() { return new ArrayList<Visitor>(history); }

    /** Restores the cycle count when a park is loaded from storage; rejects negative values. */
    public void setCycleCount(int cycleCount) {
        if (cycleCount < 0) {
            throw new IllegalArgumentException("Cycle count cannot be negative: " + cycleCount);
        }
        this.cycleCount = cycleCount;
    }

    /** Assigns a staff member to operate this attraction. */
    public void assignOperator(Staff staff) {
        this.operator = staff;
        if (staff == null) {
            System.out.println("[OPERATOR] " + name + " no longer has an operator.");
        } else {
            System.out.println("[OPERATOR] " + staff.getName() + " now operates " + name + ".");
        }
    }

    /** Removes the current operator, reporting when there was none. */
    public void removeOperator() {
        if (operator == null) {
            System.out.println("[OPERATOR] " + name + " has no operator to remove.");
            return;
        }
        System.out.println("[OPERATOR] " + operator.getName() + " has left " + name + ".");
        this.operator = null;
    }

    /** Returns the kind of attraction, for example "Ride" or "Show". */
    public abstract String getType();

    /** Runs one cycle, serving visitors according to this attraction's own rule. */
    public abstract void runCycle();

    /** Adds a visitor to the end of the waiting line. */
    public void addToQueue(Visitor visitor) {
        if (visitor == null) {
            System.out.println("[FAIL] Nobody can join the line for " + name + ": no visitor was given.");
            return;
        }
        queue.offer(visitor);
        System.out.println("[QUEUE] " + visitor.getName() + " joined the line for " + name
                + " at position " + queue.size() + ".");
    }

    /** Removes and returns the visitor who has waited longest, or null when nobody is waiting. */
    public Visitor serveNextVisitor() {
        Visitor next = queue.poll();
        if (next == null) {
            System.out.println("[QUEUE] Nobody is waiting for " + name + ".");
            return null;
        }
        System.out.println("[QUEUE] " + next.getName() + " was removed from the line for " + name + ".");
        return next;
    }

    /** Displays the waiting line in arrival order. */
    public void displayQueue() {
        System.out.println("[QUEUE] Waiting line for " + name + " (" + queue.size() + "):");
        if (queue.isEmpty()) {
            System.out.println("        (empty)");
            return;
        }
        int position = 1;
        for (Visitor visitor : queue) {
            System.out.println("        " + position + ". " + visitor);
            position++;
        }
    }

    /** Records a visitor in the visit history. */
    public void recordInHistory(Visitor visitor) {
        if (visitor == null) {
            System.out.println("[FAIL] Nobody can be recorded in the history of " + name
                    + ": no visitor was given.");
            return;
        }
        history.add(visitor);
        System.out.println("[HISTORY] " + visitor.getName() + " was recorded in the history of "
                + name + ".");
    }

    /** Returns true when this visitor already appears in the history. */
    public boolean hasVisited(Visitor visitor) {
        for (Visitor recorded : history) {
            if (recorded.equals(visitor)) {
                return true;
            }
        }
        return false;
    }

    /** Displays the whole history in the order the visits were recorded. */
    public void displayHistory() {
        System.out.println("[HISTORY] Visit history of " + name + " (" + history.size() + "):");
        if (history.isEmpty()) {
            System.out.println("        (empty)");
            return;
        }
        int position = 1;
        for (Visitor visitor : history) {
            System.out.println("        " + position + ". " + visitor);
            position++;
        }
    }

    /** Displays the history ordered by age, youngest first, using Visitor's natural ordering. */
    public void displayHistoryByAge() {
        List<Visitor> ordered = new ArrayList<Visitor>(history);
        Collections.sort(ordered);
        System.out.println("[HISTORY] Visit history of " + name + " ordered by age:");
        int position = 1;
        for (Visitor visitor : ordered) {
            System.out.println("        " + position + ". " + visitor);
            position++;
        }
    }

    /**
     * Displays the history ordered by name and then age, using an external Comparator so that
     * a second ordering can be supplied without touching Visitor's natural ordering.
     */
    public void displayHistoryByNameAndAge() {
        List<Visitor> ordered = new ArrayList<Visitor>(history);
        Collections.sort(ordered, new VisitorNameThenAgeComparator());
        System.out.println("[HISTORY] Visit history of " + name + " ordered by name then age:");
        int position = 1;
        for (Visitor visitor : ordered) {
            System.out.println("        " + position + ". " + visitor);
            position++;
        }
    }

    /** Serves up to the given number of visitors from the front of the line and counts one cycle. */
    protected int serveFromLine(int seats) {
        int served = 0;
        while (served < seats) {
            Visitor visitor = queue.poll();
            if (visitor == null) {
                break;
            }
            history.add(visitor);
            served++;
            System.out.println("        " + visitor.getName() + " entered " + name
                    + " and was moved to the history.");
        }
        cycleCount++;
        return served;
    }

    /** Returns the attraction in a readable form. */
    @Override
    public String toString() {
        String operatorName = "none";
        if (operator != null) {
            operatorName = operator.getName();
        }
        return getType() + "[id=" + id + ", name=" + name + ", capacity=" + capacity
                + ", waiting=" + queue.size() + ", served=" + history.size()
                + ", cycles=" + cycleCount + ", operator=" + operatorName
                + extraDetails() + "]";
    }

    /** Returns any extra state a concrete kind of attraction adds, for printing. */
    protected String extraDetails() { return ""; }
}
