import java.util.Comparator;

// Sorts Visitors by last name (ascending) and age (descending)
public class VisitorComparator implements Comparator<Visitor> {
    @Override
    public int compare(Visitor v1, Visitor v2) {
        // First compare last names (primary key)
        int lastNameCompare = v1.getLastName().compareToIgnoreCase(v2.getLastName());
        if (lastNameCompare != 0) {
            return lastNameCompare;
        }
        // If last names are equal, compare ages (descending)
        return Integer.compare(v2.getAge(), v1.getAge());
    }
}