/**
 * Entry point for Assessment 2: Theme Park Attraction and Visitor Management System.
 *
 * <p>This class contains the {@code main} method that demonstrates the implementation
 * and functionality of all eight parts of the assessment. The park employs staff who
 * operate its attractions (rides and shows) and admits visitors who queue for and take
 * part in them. The system keeps track of who is waiting, who has been served, moves
 * visitors through cycles, and backs up and restores that information so it survives
 * a restart.</p>
 *
 * <p>The {@code main} method is segmented into eight logical parts using comments,
 * one for each part of the assessment brief.</p>
 *
 * @author  Yang Cao
 * @version 1.0
 * @since   2026-11-29
 */
import java.util.ArrayList;
import java.util.Collections;

public class AssignmentTwo {

    /**
     * Program entry point. Each of the eight assessment parts is demonstrated
     * in its own commented section below.
     *
     * @param args command line arguments (not used)
     */
    public static void main(String[] args) {

        // =====================================================================
        // Part 1 - Modelling the park's people
        // Create staff and visitor objects, print them to show all details,
        // and show that visitors can be ordered by age.
        // =====================================================================
        System.out.println("========== Part 1: Modelling the park's people ==========");

        Staff staffA = new Staff(1001, "Mia Chen", 34, "Ride Operator");
        Staff staffB = new Staff(1002, "Liam Patel", 28);
        System.out.println(staffA);
        System.out.println(staffB);

        Visitor visitorA = new Visitor(2001, "Ava Wright", 32, "Season Pass");
        Visitor visitorB = new Visitor(2002, "Noah Kim", 19);
        Visitor visitorC = new Visitor(2003, "Emma Lopez", 45, "Day Pass");
        Visitor visitorD = new Visitor(2004, "Jack Turner", 19);
        System.out.println(visitorA);
        System.out.println(visitorB);
        System.out.println(visitorC);
        System.out.println(visitorD);

        // two objects sharing an id are recognised as the same person
        Visitor visitorARepeat = new Visitor(2001, "Ava Wright", 32, "Season Pass");
        System.out.println("visitorA and visitorARepeat are the same person: "
                + visitorA.equals(visitorARepeat));

        // a rejected value leaves the object in its previous, valid state
        System.out.println("Attempt to set age -5: " + visitorA.setAge(-5)
                + ", age is still " + visitorA.getAge());

        // visitors can be ordered by age
        ArrayList<Visitor> visitors = new ArrayList<Visitor>();
        visitors.add(visitorA);
        visitors.add(visitorB);
        visitors.add(visitorC);
        visitors.add(visitorD);
        System.out.println("-- Waiting to be ordered --");
        for (Visitor v : visitors) {
            System.out.println("   " + v);
        }
        Collections.sort(visitors);
        System.out.println("-- Ordered by age --");
        for (Visitor v : visitors) {
            System.out.println("   " + v);
        }

        // =====================================================================
        // Part 2 - Modelling the park's attractions
        // Create at least one Ride, one Show and one Toilet; assign and remove
        // an operator; have a staff member inspect a Ride and a Toilet through the
        // shared Inspectable contract, recording the outcome and showing the object
        // is closed during the inspection. A Show is not inspectable and is not
        // passed to the inspection method at all.
        // =====================================================================
        System.out.println("========== Part 2: Modelling the park's attractions ==========");
        Ride coaster = new Ride(101, "Thunder Run", 2);
        Show circus = new Show(102, "Sky Circus", 3);
        Toilet toilet = new Toilet(103, "Main Gate Restrooms");
        System.out.println(coaster);
        System.out.println(circus);
        System.out.println(toilet);

        // an operator can be assigned, removed and assigned again
        coaster.assignOperator(staffA);
        circus.assignOperator(staffB);
        System.out.println("Operator of " + coaster.getName() + ": " + coaster.getOperator().getName());
        coaster.removeOperator();
        System.out.println("Operator after removal: " + coaster.getOperator());
        coaster.assignOperator(staffA);

        // one staff member carries out any inspection through the shared Inspectable contract,
        // so the same method serves a ride and a toilet even though they share no ancestor;
        // a show is not inspectable and is deliberately left out
        String rideOutcome = staffB.performInspection(coaster);
        System.out.println("Inspection recorded on the ride: " + coaster.getLastInspectionResult());
        System.out.println("Is the ride open during the inspection? " + coaster.isOpen());
        coaster.finishInspection();
        System.out.println("Is the ride open after the inspection? " + coaster.isOpen());

        // a toilet does not extend Attraction but is inspectable in exactly the same way
        String toiletOutcome = staffA.performInspection(toilet);
        System.out.println("Inspection recorded on the toilet: " + toilet.getLastInspectionResult());
        System.out.println("Outcomes returned to the caller: " + rideOutcome.length()
                + " and " + toiletOutcome.length() + " characters.");
        System.out.println("Is the toilet open during the inspection? " + toilet.isOpen());
        toilet.finishInspection();
        System.out.println("Is the toilet open after the inspection? " + toilet.isOpen());

        // =====================================================================
        // Part 3 - The waiting line
        // Add several visitors to an attraction's line, display the line,
        // remove the next visitor to be served, and display the line again.
        // =====================================================================
        System.out.println("========== Part 3: The waiting line ==========");
        coaster.addToQueue(visitorA);
        coaster.addToQueue(visitorB);
        coaster.addToQueue(visitorC);
        System.out.println("-- Line before anybody is served --");
        coaster.displayQueue();
        Visitor nextVisitor = coaster.serveNextVisitor();
        System.out.println("Visitor taken from the front of the line: " + nextVisitor);
        System.out.println("-- Line after one visitor was removed --");
        coaster.displayQueue();
        coaster.serveNextVisitor();
        coaster.serveNextVisitor();
        System.out.println("-- Line once everybody has been removed --");
        coaster.serveNextVisitor();
        coaster.displayQueue();

        // =====================================================================
        // Part 4 - The visit history
        // Record several visitors in the history, check whether a given
        // visitor appears, report the count, and display the history in
        // both required orders.
        // =====================================================================
        System.out.println("========== Part 4: The visit history ==========");
        Visitor sameNameVisitor = new Visitor(2010, "Ava Wright", 22, "Day Pass");
        coaster.recordInHistory(visitorD);
        coaster.recordInHistory(visitorC);
        coaster.recordInHistory(visitorA);
        coaster.recordInHistory(sameNameVisitor);
        coaster.recordInHistory(visitorB);
        System.out.println("Visits recorded for " + coaster.getName() + ": " + coaster.historySize());
        System.out.println("Has " + visitorA.getName() + " visited? " + coaster.hasVisited(visitorA));
        Visitor stranger = new Visitor(2009, "Zoe Brooks", 21, "Day Pass");
        System.out.println("Has " + stranger.getName() + " visited? " + coaster.hasVisited(stranger));
        System.out.println("-- History in the order the visits were recorded --");
        coaster.displayHistory();
        System.out.println("-- History ordered by age --");
        coaster.displayHistoryByAge();
        System.out.println("-- History ordered by name and then age --");
        coaster.displayHistoryByNameAndAge();

        // =====================================================================
        // Part 5 - Operating an attraction
        // Set up rides and shows, assign an operator and waiting visitors,
        // run cycles, and show the waiting line, the visit history and the
        // number of cycles before and after. Include a ride correctly
        // refusing to run (empty queue / closed for inspection) and a show
        // going ahead to an empty house.
        // =====================================================================
        System.out.println("========== Part 5: Operating an attraction ==========");
        Ride ghostTrain = new Ride(104, "Ghost Train", 2);
        System.out.println("-- Refused: no operator is assigned --");
        ghostTrain.runCycle();
        ghostTrain.assignOperator(staffA);
        System.out.println("-- Refused: nobody is waiting --");
        ghostTrain.runCycle();
        ghostTrain.addToQueue(visitorB);
        ghostTrain.addToQueue(visitorC);
        System.out.println("-- Refused: the ride is closed for inspection --");
        staffB.performInspection(ghostTrain);
        ghostTrain.runCycle();
        ghostTrain.finishInspection();

        System.out.println("-- A ride completing a cycle --");
        ghostTrain.addToQueue(visitorD);
        int rideCyclesBefore = ghostTrain.getCycleCount();
        int rideServedBefore = ghostTrain.historySize();
        ghostTrain.runCycle();
        System.out.println("Waiting line after the cycle:");
        ghostTrain.displayQueue();
        System.out.println("Visit history after the cycle:");
        ghostTrain.displayHistory();
        System.out.println("Cycles before: " + rideCyclesBefore + ", cycles after: " + ghostTrain.getCycleCount());
        System.out.println("Visitors served before: " + rideServedBefore
                + ", visitors served after: " + ghostTrain.historySize());

        System.out.println("-- Refused: a show with no operator --");
        Show operatorlessShow = new Show(106, "River Dance", 2);
        operatorlessShow.runCycle();

        System.out.println("-- A show running to an empty house --");
        Show nightParade = new Show(105, "Night Parade", 3);
        nightParade.assignOperator(staffB);
        nightParade.runCycle();
        System.out.println("Cycles counted by the empty show: " + nightParade.getCycleCount());
        nightParade.addToQueue(visitorA);
        nightParade.addToQueue(visitorC);
        nightParade.runCycle();
        nightParade.displayHistory();

        System.out.println("-- A show completing a full cycle --");
        circus.addToQueue(visitorB);
        circus.addToQueue(visitorD);
        circus.runCycle();
        circus.displayQueue();
        circus.displayHistory();

        // =====================================================================
        // Part 6 - Managing the park
        // Register several attractions of different kinds, look one up by its
        // identifier, report each one's visitor count, and report the number
        // of distinct visitors across the whole park.
        // =====================================================================
        System.out.println("========== Part 6: Managing the park ==========");
        ParkManager park = new ParkManager();
        park.register(coaster);
        park.register(circus);
        park.register(ghostTrain);
        park.register(nightParade);
        System.out.println("-- Registering the same ride a second time --");
        park.register(coaster);
        System.out.println("-- Lookup by identifier --");
        System.out.println("Attraction 102: " + park.findById(102));
        System.out.println("Attraction 999: " + park.findById(999));
        System.out.println("-- Every attraction in the park --");
        park.displayAll();
        System.out.println("-- Visitor totals --");
        System.out.println("Seats served in total, a repeat visitor counted each time: " + park.totalSeatsServed());
        System.out.println("Distinct visitors served anywhere in the park: " + park.distinctVisitorCount());

        // =====================================================================
        // Part 7 - Backing up and restoring the park
        // Build a park with several attractions (each with visitors waiting
        // and visitors already served), save it to storage, load it into a
        // fresh park and confirm the data matches. Check the program survives
        // a missing or corrupted file.
        // =====================================================================
        System.out.println("========== Part 7: Backing up and restoring the park ==========");
        Store store = new Store("park_data_A2.txt");
        store.savePark(park);
        ParkManager restoredPark = store.loadPark();
        System.out.println("Attractions in the restored park: " + restoredPark.size());
        restoredPark.displayAll();
        System.out.println("-- Restored state of Thunder Run --");
        Attraction restoredCoaster = restoredPark.findById(101);
        System.out.println("Operator: " + restoredCoaster.getOperator());
        System.out.println("Cycles: " + restoredCoaster.getCycleCount());
        restoredCoaster.displayQueue();
        restoredCoaster.displayHistory();
        System.out.println("Seats served before saving: " + park.totalSeatsServed()
                + ", after loading: " + restoredPark.totalSeatsServed()
                + ", identical: " + (park.totalSeatsServed() == restoredPark.totalSeatsServed()));

        System.out.println("-- Loading from a file that does not exist --");
        Store missingStore = new Store("no_such_backup_A2.txt");
        ParkManager emptyPark = missingStore.loadPark();
        System.out.println("Attractions recovered: " + emptyPark.size());

        System.out.println("-- Loading from a file holding malformed lines --");
        Store corruptStore = new Store("park_corrupt_A2.txt");
        corruptStore.writeCorruptDemoFile();
        ParkManager partialPark = corruptStore.loadPark();
        System.out.println("Attractions recovered: " + partialPark.size());
        partialPark.displayAll();

        // =====================================================================
        // Part 8 - Running the park concurrently
        // Run several attractions at the same time, wait until they have all
        // finished, and then report the final park-wide total of visitors
        // served.
        // =====================================================================
        System.out.println("========== Part 8: Running the park concurrently ==========");
        Ride cometCoaster = new Ride(201, "Comet Coaster", 2);
        Show starlightShow = new Show(202, "Starlight Show", 2);
        cometCoaster.assignOperator(staffA);
        starlightShow.assignOperator(staffB);
        for (int i = 0; i < 4; i++) {
            cometCoaster.addToQueue(new Visitor(3001 + i, "Coaster Rider " + (i + 1), 20 + i, "Day Pass"));
            starlightShow.addToQueue(new Visitor(3101 + i, "Show Guest " + (i + 1), 30 + i, "Season Pass"));
        }
        ParkTask coasterTask = new ParkTask(cometCoaster, 2);
        ParkTask showTask = new ParkTask(starlightShow, 2);
        System.out.println("Starting " + coasterTask.getName() + " and " + showTask.getName() + " together.");
        coasterTask.start();
        showTask.start();
        try {
            coasterTask.join();
            showTask.join();
        } catch (InterruptedException e) {
            System.out.println("The main thread was interrupted while waiting: " + e.getMessage());
        }
        System.out.println("Comet Coaster cycles: " + cometCoaster.getCycleCount()
                + ", visitors served: " + cometCoaster.historySize());
        System.out.println("Starlight Show cycles: " + starlightShow.getCycleCount()
                + ", visitors served: " + starlightShow.historySize());
        System.out.println("Total visitors served across the park: " + ParkTask.getTotalServed());

        System.out.println("========== Simulation finished ==========");
    }
}
