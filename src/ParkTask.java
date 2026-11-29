/**
 * A thread that runs one attraction for a number of cycles and adds the visitors it
 * served to the park-wide total, which is guarded by a lock on the class.
 * @author Yang Cao
 * @version 1.0
 */
public class ParkTask extends Thread {

    private static int totalServed = 0;

    private Attraction attraction;
    private int rounds;

    /** Creates a task that will run the attraction for the given number of cycles. */
    public ParkTask(Attraction attraction, int rounds) {
        super(attraction.getName());
        this.attraction = attraction;
        this.rounds = rounds;
    }

    /** Adds the served visitors to the shared total under the class lock. */
    public static synchronized void addServed(int count) {
        totalServed = totalServed + count;
    }

    /** Returns the total number of visitors served across the whole park. */
    public static synchronized int getTotalServed() {
        return totalServed;
    }

    /** Runs the attraction for the requested number of cycles. */
    @Override
    public void run() {
        for (int i = 0; i < rounds; i++) {
            int before = attraction.getHistory().size();
            attraction.runCycle();
            int served = attraction.getHistory().size() - before;
            if (served > 0) {
                addServed(served);
            }
            System.out.println("[THREAD] " + getName() + " finished cycle " + (i + 1)
                    + " and served " + served + " visitor(s).");
        }
    }
}
