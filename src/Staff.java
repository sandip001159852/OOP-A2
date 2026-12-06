/**
 * A member of theme park staff who operates the park's attractions.
 * Fields are private with validated setters, so no invalid state is possible.
 * @author Yang Cao
 * @version 1.0
 */
public class Staff {
    private int id;
    private String name;
    private int age;
    private String role;
    private int inspectionsPerformed;
    /** Creates a staff member with all details supplied. */
    public Staff(int id, String name, int age, String role) {
        setId(id);
        setName(name);
        setAge(age);
        setRole(role);
    }
    /** Creates a staff member without a role, defaulting to "Attendant". */
    public Staff(int id, String name, int age) {
        this(id, name, age, "Attendant");
    }
    /** Returns the identifier. */
    public int getId() { return id; }
    /** Returns the name. */
    public String getName() { return name; }
    /** Returns the age. */
    public int getAge() { return age; }
    /** Returns the role. */
    public String getRole() { return role; }
    /** Returns how many inspections this staff member has carried out. */
    public int getInspectionsPerformed() { return inspectionsPerformed; }

    /**
     * Carries out an inspection of anything that honours the Inspectable contract, whether that
     * is a ride or a facility such as a toilet, and returns the recorded outcome.
     * @param facility the thing to inspect, or null when there is nothing to inspect
     * @return the outcome of the inspection, or null when no facility was supplied
     */
    public String performInspection(Inspectable facility) {
        if (facility == null) {
            System.out.println("[FAIL] " + name + " was asked to inspect nothing at all.");
            return null;
        }
        String outcome = facility.inspect(this);
        inspectionsPerformed++;
        System.out.println("[INSPECT] " + name + " has now carried out " + inspectionsPerformed
                + " inspection(s).");
        return outcome;
    }
    /** Sets the id; rejects non-positive values. */
    public boolean setId(int id) {
        if (id <= 0) {
            System.out.println("[FAIL] Staff id must be a positive number: " + id);
            return false;
        }
        this.id = id;
        return true;
    }
    /** Sets the name; rejects null or blank values. */
    public boolean setName(String name) {
        if (name == null || name.trim().isEmpty()) {
            System.out.println("[FAIL] Staff name cannot be empty.");
            return false;
        }
        this.name = name;
        return true;
    }
    /** Sets the age; rejects values outside 16-100. */
    public boolean setAge(int age) {
        if (age < 16 || age > 100) {
            System.out.println("[FAIL] Staff age out of range: " + age);
            return false;
        }
        this.age = age;
        return true;
    }
    /** Sets the role; rejects null or blank values. */
    public boolean setRole(String role) {
        if (role == null || role.trim().isEmpty()) {
            System.out.println("[FAIL] Staff role cannot be empty.");
            return false;
        }
        this.role = role;
        return true;
    }
    /** Returns all staff details in a readable form. */
    @Override public String toString() { return "Staff[id=" + id + ", name=" + name + ", age=" + age + ", role=" + role + "]"; }
}
