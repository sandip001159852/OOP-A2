import java.io.BufferedReader;
import java.io.BufferedWriter;
import java.io.File;
import java.io.FileReader;
import java.io.FileWriter;
import java.io.IOException;
import java.util.ArrayList;
import java.util.HashMap;

/**
 * Saves a park to a plain text file and loads it back with buffered readers and writers.
 * Each line is one tagged record: ATTRACTION, OPERATOR, QUEUE or HISTORY.
 * @author Yang Cao
 * @version 1.0
 */
public class Store {

    private String fileName;

    /** Creates a store that reads and writes the given file. */
    public Store(String fileName) { this.fileName = fileName; }

    /** Returns the file this store uses. */
    public String getFileName() { return fileName; }

    /** Writes every attraction, operator, waiting visitor and served visitor to the file. */
    public void savePark(ParkManager park) {
        BufferedWriter writer = null;
        try {
            writer = new BufferedWriter(new FileWriter(fileName));
            ArrayList<Attraction> all = park.getAllAttractions();
            for (int i = 0; i < all.size(); i++) {
                Attraction attraction = all.get(i);
                writer.write("ATTRACTION," + attraction.getId() + "," + attraction.getType() + ","
                        + attraction.getName() + "," + attraction.getCapacity() + ","
                        + attraction.getCycleCount());
                writer.newLine();
                Staff operator = attraction.getOperator();
                if (operator != null) {
                    writer.write("OPERATOR," + attraction.getId() + "," + operator.getId() + ","
                            + operator.getName() + "," + operator.getAge() + "," + operator.getRole());
                    writer.newLine();
                }
                ArrayList<Visitor> queue = attraction.getQueue();
                for (int j = 0; j < queue.size(); j++) {
                    Visitor visitor = queue.get(j);
                    writer.write("QUEUE," + attraction.getId() + "," + visitor.getId() + ","
                            + visitor.getName() + "," + visitor.getAge() + "," + visitor.getTicketType());
                    writer.newLine();
                }
                ArrayList<Visitor> history = attraction.getHistory();
                for (int j = 0; j < history.size(); j++) {
                    Visitor visitor = history.get(j);
                    writer.write("HISTORY," + attraction.getId() + "," + visitor.getId() + ","
                            + visitor.getName() + "," + visitor.getAge() + "," + visitor.getTicketType());
                    writer.newLine();
                }
            }
            System.out.println("[STORE] Saved " + all.size() + " attraction(s) to " + fileName + ".");
        } catch (IOException e) {
            System.out.println("[STORE] The park could not be saved: " + e.getMessage());
        } finally {
            if (writer != null) {
                try {
                    writer.close();
                } catch (IOException e) {
                    System.out.println("[STORE] The file could not be closed: " + e.getMessage());
                }
            }
        }
    }

    /** Rebuilds a park from the file, skipping malformed lines and surviving a missing file. */
    public ParkManager loadPark() {
        ParkManager park = new ParkManager();
        File file = new File(fileName);
        if (!file.exists()) {
            System.out.println("[STORE] There is no backup at " + fileName + "; an empty park is returned.");
            return park;
        }
        HashMap<String, Attraction> byId = new HashMap<String, Attraction>();
        BufferedReader reader = null;
        int loaded = 0;
        int skipped = 0;
        try {
            reader = new BufferedReader(new FileReader(file));
            String line = reader.readLine();
            int lineNumber = 0;
            while (line != null) {
                lineNumber++;
                if (line.trim().length() > 0) {
                    try {
                        ArrayList<String> parts = fields(line);
                        String tag = parts.get(0);
                        if (tag.equals("ATTRACTION")) {
                            int id = toInt(parts.get(1));
                            String type = parts.get(2);
                            String name = parts.get(3);
                            int capacity = toInt(parts.get(4));
                            int cycles = toInt(parts.get(5));
                            Attraction attraction = null;
                            if (type.equals("Ride")) {
                                attraction = new Ride(id, name, capacity);
                            } else if (type.equals("Show")) {
                                attraction = new Show(id, name, capacity);
                            } else {
                                throw new IllegalArgumentException("unknown attraction type " + type);
                            }
                            attraction.setCycleCount(cycles);
                            park.register(attraction);
                            byId.put("" + id, attraction);
                            loaded++;
                        } else if (tag.equals("OPERATOR")) {
                            Attraction attraction = lookup(byId, parts.get(1));
                            attraction.assignOperator(new Staff(toInt(parts.get(2)), parts.get(3),
                                    toInt(parts.get(4)), parts.get(5)));
                        } else if (tag.equals("QUEUE")) {
                            Attraction attraction = lookup(byId, parts.get(1));
                            attraction.getQueue().add(new Visitor(toInt(parts.get(2)), parts.get(3),
                                    toInt(parts.get(4)), parts.get(5)));
                        } else if (tag.equals("HISTORY")) {
                            Attraction attraction = lookup(byId, parts.get(1));
                            attraction.getHistory().add(new Visitor(toInt(parts.get(2)), parts.get(3),
                                    toInt(parts.get(4)), parts.get(5)));
                        } else {
                            throw new IllegalArgumentException("unknown record type " + tag);
                        }
                    } catch (RuntimeException e) {
                        skipped++;
                        System.out.println("[STORE] Line " + lineNumber + " skipped: " + e.getMessage());
                    }
                }
                line = reader.readLine();
            }
            System.out.println("[STORE] Loaded " + loaded + " attraction(s) from " + fileName
                    + "; " + skipped + " bad line(s) skipped.");
        } catch (IOException e) {
            System.out.println("[STORE] The file " + fileName + " could not be read: " + e.getMessage());
        } finally {
            if (reader != null) {
                try {
                    reader.close();
                } catch (IOException e) {
                    System.out.println("[STORE] The file could not be closed: " + e.getMessage());
                }
            }
        }
        return park;
    }

    /** Writes a deliberately malformed file used to demonstrate the error handling. */
    public void writeCorruptDemoFile() {
        BufferedWriter writer = null;
        try {
            writer = new BufferedWriter(new FileWriter(fileName));
            writer.write("ATTRACTION,301,Ride,Broken Coaster,2,0");
            writer.newLine();
            writer.write("QUEUE,301,9001,Test Visitor,30,Day Pass");
            writer.newLine();
            writer.write("ATTRACTION,notanumber,Ride,Bad Identifier Ride,2,0");
            writer.newLine();
            writer.write("HISTORY,999,9002,Orphan Visitor,20,Day Pass");
            writer.newLine();
            System.out.println("[STORE] A deliberately corrupted file was written to " + fileName + ".");
        } catch (IOException e) {
            System.out.println("[STORE] The demo file could not be written: " + e.getMessage());
        } finally {
            if (writer != null) {
                try {
                    writer.close();
                } catch (IOException e) {
                    System.out.println("[STORE] The file could not be closed: " + e.getMessage());
                }
            }
        }
    }

    /** Returns the attraction registered under the given identifier, throwing when it is unknown. */
    private static Attraction lookup(HashMap<String, Attraction> byId, String key) {
        Attraction attraction = byId.get(key);
        if (attraction == null) {
            throw new IllegalArgumentException("record refers to unknown attraction " + key);
        }
        return attraction;
    }

    /** Splits one line on its commas into the separate fields. */
    private static ArrayList<String> fields(String line) {
        ArrayList<String> parts = new ArrayList<String>();
        int start = 0;
        int comma = line.indexOf(',');
        while (comma >= 0) {
            parts.add(line.substring(start, comma));
            start = comma + 1;
            comma = line.indexOf(',', start);
        }
        parts.add(line.substring(start));
        return parts;
    }

    /** Converts a text field holding digits into an int, throwing when it holds anything else. */
    private static int toInt(String text) {
        if (text.length() == 0) {
            throw new NumberFormatException("empty number");
        }
        int value = 0;
        for (int i = 0; i < text.length(); i++) {
            char c = text.charAt(i);
            if (c < '0' || c > '9') {
                throw new NumberFormatException("not a whole number: " + text);
            }
            value = value * 10 + (c - '0');
        }
        return value;
    }
}
