import java.util.Comparator;

/**
 * Orders visitors by name and then, for visitors who share a name, by age.
 * This is a Comparator rather than a change to Visitor's natural ordering, so the history can
 * be presented in a second, independent order while "youngest first" stays the natural one.
 * @author Yang Cao
 * @version 1.0
 */
public class VisitorNameThenAgeComparator implements Comparator<Visitor> {

    /** Compares two visitors by name, falling back to age when the names are the same. */
    @Override
    public int compare(Visitor first, Visitor second) {
        int byName = first.getName().compareTo(second.getName());
        if (byName != 0) {
            return byName;
        }
        if (first.getAge() < second.getAge()) {
            return -1;
        }
        if (first.getAge() > second.getAge()) {
            return 1;
        }
        return 0;
    }
}
