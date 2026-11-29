import java.util.ArrayList;
import java.util.Collections;

/**
 * Abstract base for anything in the park that serves visitors in cycles.
 * It owns the waiting line, the visit history, the operator and the cycle count.
 * @author Yang Cao
 * @version 1.0
 */
public abstract class Attraction {

    private int id;
    private String name;
    private int capacity;
    private int cycleCount;
    private boolean closed;
    private Staff operator;
    private ArrayList<Visitor> queue;
    private ArrayList<Visitor> history;

    /** Creates an attraction with its identifier, name and seats per cycle. */
    public Attraction(int id, String name, int capacity) {
        this.id = id;
        this.name = name;
        this.capacity = capacity;
        this.cycleCount = 0;
        this.closed = false;
        this.queue = new ArrayList<Visitor>();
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
    /** Returns the waiting line. */
    public ArrayList<Visitor> getQueue() { return queue; }
    /** Returns the visit history. */
    public ArrayList<Visitor> getHistory() { return history; }

    /** Returns true when the attraction is open to visitors. */
    public boolean isOpen() { return !closed; }
    /** Closes the attraction, for example while it is being inspected. */
    public void close() { closed = true; }
    /** Re-opens the attraction after an inspection. */
    public void open() { closed = false; }
    /** Restores the cycle count when a park is loaded from storage. */
    public void setCycleCount(int cycleCount) { this.cycleCount = cycleCount; }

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
        queue.add(visitor);
        System.out.println("[QUEUE] " + visitor.getName() + " joined the line for " + name + " at position " + queue.size() + ".");
    }

    /** Removes and returns the visitor who has waited longest, or null when nobody is waiting. */
    public Visitor serveNextVisitor() {
        if (queue.isEmpty()) {
            System.out.println("[QUEUE] Nobody is waiting for " + name + ".");
            return null;
        }
        Visitor next = queue.remove(0);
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
        for (int i = 0; i < queue.size(); i++) {
            System.out.println("        " + (i + 1) + ". " + queue.get(i));
        }
    }

    /** Records a visitor in the visit history. */
    public void recordInHistory(Visitor visitor) {
        history.add(visitor);
        System.out.println("[HISTORY] " + visitor.getName() + " was recorded in the history of " + name + ".");
    }

    /** Returns true when this visitor already appears in the history. */
    public boolean hasVisited(Visitor visitor) {
        for (int i = 0; i < history.size(); i++) {
            if (history.get(i).equals(visitor)) {
                return true;
            }
        }
        return false;
    }

    /** Returns how many visits have been recorded. */
    public int historySize() { return history.size(); }

    /** Displays the whole history in the order the visits were recorded. */
    public void displayHistory() {
        System.out.println("[HISTORY] Visit history of " + name + " (" + history.size() + "):");
        if (history.isEmpty()) {
            System.out.println("        (empty)");
            return;
        }
        for (int i = 0; i < history.size(); i++) {
            System.out.println("        " + (i + 1) + ". " + history.get(i));
        }
    }

    /** Displays the history ordered by age, youngest first, using Visitor's Comparable. */
    public void displayHistoryByAge() {
        ArrayList<Visitor> ordered = new ArrayList<Visitor>(history);
        Collections.sort(ordered);
        System.out.println("[HISTORY] Visit history of " + name + " ordered by age:");
        for (int i = 0; i < ordered.size(); i++) {
            System.out.println("        " + (i + 1) + ". " + ordered.get(i));
        }
    }

    /** Displays the history ordered by name and then age, using a hand-written insertion sort. */
    public void displayHistoryByNameAndAge() {
        ArrayList<Visitor> ordered = new ArrayList<Visitor>(history);
        sortByNameThenAge(ordered);
        System.out.println("[HISTORY] Visit history of " + name + " ordered by name then age:");
        for (int i = 0; i < ordered.size(); i++) {
            System.out.println("        " + (i + 1) + ". " + ordered.get(i));
        }
    }

    /** Orders a copy of the given list by name and then age with an insertion sort. */
    private static void sortByNameThenAge(ArrayList<Visitor> list) {
        for (int i = 1; i < list.size(); i++) {
            Visitor key = list.get(i);
            int j = i - 1;
            while (j >= 0 && comesAfter(list.get(j), key)) {
                list.set(j + 1, list.get(j));
                j--;
            }
            list.set(j + 1, key);
        }
    }

    /** Returns true when the first visitor should be ordered after the second by name then age. */
    private static boolean comesAfter(Visitor first, Visitor second) {
        int byName = first.getName().compareTo(second.getName());
        if (byName > 0) {
            return true;
        }
        if (byName < 0) {
            return false;
        }
        return first.getAge() > second.getAge();
    }

    /** Serves up to the given number of visitors from the front of the line and counts one cycle. */
    protected int serveFromLine(int seats) {
        int served = 0;
        while (served < seats && !queue.isEmpty()) {
            Visitor visitor = queue.remove(0);
            history.add(visitor);
            served++;
            System.out.println("        " + visitor.getName() + " entered " + name + " and was moved to the history.");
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
                + ", open=" + !closed + "]";
    }
}
