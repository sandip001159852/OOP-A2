import java.util.ArrayList;
import java.util.HashMap;
import java.util.HashSet;

/**
 * Holds every attraction in the park and answers park-wide questions about them.
 * @author Yang Cao
 * @version 1.0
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
    public ArrayList<Attraction> getAllAttractions() {
        ArrayList<Attraction> all = new ArrayList<Attraction>();
        for (Attraction attraction : attractions.values()) {
            all.add(attraction);
        }
        return all;
    }

    /** Returns the total number of seats served, counting a repeat visitor again each time. */
    public int totalSeatsServed() {
        int total = 0;
        ArrayList<Attraction> all = getAllAttractions();
        for (int i = 0; i < all.size(); i++) {
            total = total + all.get(i).getHistory().size();
        }
        return total;
    }

    /** Returns how many distinct visitors have been served anywhere in the park. */
    public int distinctVisitorCount() {
        HashSet<Visitor> seen = new HashSet<Visitor>();
        ArrayList<Attraction> all = getAllAttractions();
        for (int i = 0; i < all.size(); i++) {
            ArrayList<Visitor> history = all.get(i).getHistory();
            for (int j = 0; j < history.size(); j++) {
                seen.add(history.get(j));
            }
        }
        return seen.size();
    }

    /** Displays every attraction with its waiting and served counts. */
    public void displayAll() {
        ArrayList<Attraction> all = getAllAttractions();
        System.out.println("[PARK] " + all.size() + " attraction(s) registered:");
        for (int i = 0; i < all.size(); i++) {
            System.out.println("        " + all.get(i));
        }
    }
}
