import java.util.ArrayList;
import java.util.HashMap;
import java.util.HashSet;
import java.util.List;

/**
 * Holds every attraction in the park and answers park-wide questions about them.
 * Attractions are keyed by their identifier in a HashMap, so a lookup by id is a single step
 * rather than a search, and distinct visitors are united in a HashSet, which keeps one copy of
 * each visitor and relies on Visitor's equals and hashCode.
 * @author Yang Cao
 * @version 1.1
 */
public class ParkManager {

    private HashMap<String, Attraction> attractions;

    /** Creates an empty park. */
    public ParkManager() { this.attractions = new HashMap<String, Attraction>(); }

    /** Registers an attraction, returning false when its identifier is already used. */
    public boolean register(Attraction attraction) {
        String key = "" + attraction.getId();
        if (attractions.containsKey(key)) {
            System.out.println("[PARK] Identifier " + key + " is already used; "
                    + attraction.getName() + " was not registered.");
            return false;
        }
        attractions.put(key, attraction);
        System.out.println("[PARK] Registered " + attraction.getType() + " "
                + attraction.getName() + " with identifier " + key + ".");
        return true;
    }

    /** Returns the attraction with the given identifier, or null when there is none. */
    public Attraction findById(int id) { return attractions.get("" + id); }

    /** Returns how many attractions are registered. */
    public int size() { return attractions.size(); }

    /** Returns every registered attraction. */
    public List<Attraction> getAllAttractions() {
        return new ArrayList<Attraction>(attractions.values());
    }

    /** Returns the total number of seats served, counting a repeat visitor again each time. */
    public int totalSeatsServed() {
        int total = 0;
        for (Attraction attraction : getAllAttractions()) {
            total = total + attraction.historySize();
        }
        return total;
    }

    /** Returns how many distinct visitors have been served anywhere in the park. */
    public int distinctVisitorCount() {
        HashSet<Visitor> seen = new HashSet<Visitor>();
        for (Attraction attraction : getAllAttractions()) {
            for (Visitor visitor : attraction.historySnapshot()) {
                seen.add(visitor);
            }
        }
        return seen.size();
    }

    /** Displays every attraction with its waiting and served counts. */
    public void displayAll() {
        List<Attraction> all = getAllAttractions();
        System.out.println("[PARK] " + all.size() + " attraction(s) registered:");
        for (Attraction attraction : all) {
            System.out.println("        " + attraction);
        }
    }
}
