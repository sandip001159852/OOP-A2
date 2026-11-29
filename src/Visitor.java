/**
 * A person who visits the theme park and queues for its attractions.
 * Fields are private with validated setters; two visitors are the same person
 * when their identifiers match; visitors are ordered by age via Comparable.
 * @author Yang Cao
 * @version 1.0
 */
public class Visitor implements Comparable<Visitor> {
    private int id;
    private String name;
    private int age;
    private String ticketType;
    /** Creates a visitor with all details supplied. */
    public Visitor(int id, String name, int age, String ticketType) {
        setId(id);
        setName(name);
        setAge(age);
        setTicketType(ticketType);
    }
    /** Creates a visitor without a ticket type, defaulting to "Day Pass". */
    public Visitor(int id, String name, int age) {
        this(id, name, age, "Day Pass");
    }
    /** Returns the identifier. */
    public int getId() { return id; }
    /** Returns the name. */
    public String getName() { return name; }
    /** Returns the age. */
    public int getAge() { return age; }
    /** Returns the ticket type. */
    public String getTicketType() { return ticketType; }
    /** Sets the id; rejects non-positive values. */
    public boolean setId(int id) {
        if (id <= 0) {
            System.out.println("[FAIL] Visitor id must be a positive number: " + id);
            return false;
        }
        this.id = id;
        return true;
    }
    /** Sets the name; rejects null or blank values. */
    public boolean setName(String name) {
        if (name == null || name.trim().isEmpty()) {
            System.out.println("[FAIL] Visitor name cannot be empty.");
            return false;
        }
        this.name = name;
        return true;
    }
    /** Sets the age; rejects values outside 1-120. */
    public boolean setAge(int age) {
        if (age < 1 || age > 120) {
            System.out.println("[FAIL] Visitor age out of range: " + age);
            return false;
        }
        this.age = age;
        return true;
    }
    /** Sets the ticket type; rejects null or blank values. */
    public boolean setTicketType(String ticketType) {
        if (ticketType == null || ticketType.trim().isEmpty()) {
            System.out.println("[FAIL] Visitor ticket type cannot be empty.");
            return false;
        }
        this.ticketType = ticketType;
        return true;
    }
    /** Orders visitors by age, youngest first. */
    @Override public int compareTo(Visitor other) {
        if (this.age < other.age) {
            return -1;
        }
        if (this.age > other.age) {
            return 1;
        }
        return 0;
    }
    /** Two visitors are the same person when they share the same identifier. */
    @Override public boolean equals(Object o) {
        if (this == o) return true;
        if (!(o instanceof Visitor)) return false;
        return this.id == ((Visitor) o).id;
    }
    /** Returns the identifier as the hash code. */
    @Override public int hashCode() { return id; }
    /** Returns all visitor details in a readable form. */
    @Override public String toString() {
        return "Visitor[id=" + id + ", name=" + name + ", age=" + age + ", ticket=" + ticketType + "]";
    }
}
