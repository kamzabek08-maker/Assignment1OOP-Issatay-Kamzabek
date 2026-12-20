/**
 * All lockers of the gym. Rules 2 and 3 are here.
 * The lockers are kept in an array (no collections allowed).
 */
public class LockerRoom {
    private static final int MAX_CAPACITY = 1000;

    private Locker[] lockers;
    private int count; // how many lockers are already added

    public LockerRoom(int capacity) {
        if (capacity < 1 || capacity > MAX_CAPACITY) {
            throw new IllegalArgumentException("the capacity must be 1-" + MAX_CAPACITY);
        }
        lockers = new Locker[capacity];
        count = 0;
    }

    /** Adds a locker. Its number is the next one: 1, 2, 3, ... */
    public Locker addLocker(int size) {
        if (count == lockers.length) {
            throw new IllegalStateException("the locker room is full");
        }
        Locker locker = new Locker(count + 1, size); // throws if the size is wrong
        lockers[count] = locker;
        count++;
        return locker;
    }

    /** Rule 2 + rule 3: gives the student the smallest free locker that fits. */
    public Locker put(Student student) {
        if (student == null) {
            throw new IllegalArgumentException("a student must not be null");
        }
        if (hasLocker(student.getName())) {
            throw new IllegalStateException(student.getName() + " already has a locker");
        }
        Locker best = null;
        for (int i = 0; i < count; i++) {
            Locker current = lockers[i];
            if (current.isFree() && current.fits(student)) {
                // "<" (not "<="): on equal sizes the smaller number stays
                if (best == null || current.getSize() < best.getSize()) {
                    best = current;
                }
            }
        }
        if (best == null) {
            throw new IllegalStateException("no free locker for " + student.getName());
        }
        best.put(student);
        return best;
    }

    /** The student takes the bag back. Returns the locker that became free. */
    public Locker take(String name) {
        Locker locker = find(name);
        locker.take();
        return locker;
    }

    public boolean hasLocker(String name) {
        return search(name) != null;
    }

    /** Finds the locker of the student, or throws "X has no locker". */
    public Locker find(String name) {
        Locker locker = search(name);
        if (locker == null) {
            throw new IllegalStateException(name + " has no locker");
        }
        return locker;
    }

    private Locker search(String name) {
        for (int i = 0; i < count; i++) {
            Student owner = lockers[i].getOwner();
            if (owner != null && owner.getName().equals(name)) {
                return lockers[i];
            }
        }
        return null;
    }

    public int getCount() {
        return count;
    }

    public Locker getLocker(int index) {
        if (index < 0 || index >= count) {
            throw new IllegalArgumentException("there is no locker with index " + index);
        }
        return lockers[index];
    }

    public int getOccupiedCount() {
        int result = 0;
        for (int i = 0; i < count; i++) {
            if (!lockers[i].isFree()) {
                result++;
            }
        }
        return result;
    }

    /** Sum of the sizes of the free lockers. */
    public int getFreeVolume() {
        int result = 0;
        for (int i = 0; i < count; i++) {
            if (lockers[i].isFree()) {
                result += lockers[i].getSize();
            }
        }
        return result;
    }

    /** Sum of the sizes of the occupied lockers. */
    public int getOccupiedVolume() {
        int result = 0;
        for (int i = 0; i < count; i++) {
            if (!lockers[i].isFree()) {
                result += lockers[i].getSize();
            }
        }
        return result;
    }

    /** Sum of the bags that lie in lockers. */
    public int getBagsVolume() {
        return getOccupiedVolume() - getEmptyVolume();
    }

    /** Sum of the empty space of the occupied lockers. */
    public int getEmptyVolume() {
        int result = 0;
        for (int i = 0; i < count; i++) {
            if (!lockers[i].isFree()) {
                result += lockers[i].getEmptySpace();
            }
        }
        return result;
    }

    /** All lockers, one per line (command "status"). */
    public String status() {
        StringBuilder sb = new StringBuilder();
        for (int i = 0; i < count; i++) {
            if (i > 0) {
                sb.append("\n");
            }
            sb.append(lockers[i].toString());
        }
        return sb.toString();
    }

    /** All lockers with the empty space and the totals (command "report"). */
    public String report() {
        StringBuilder sb = new StringBuilder();
        for (int i = 0; i < count; i++) {
            sb.append(lockers[i].toReportString()).append("\n");
        }
        sb.append("Occupied lockers: ").append(getOccupiedCount()).append(" of ").append(count).append("\n");
        sb.append("Free volume: ").append(getFreeVolume()).append(" l\n");
        sb.append("Occupied volume: ").append(getOccupiedVolume()).append(" l (bags ")
          .append(getBagsVolume()).append(" l, empty ").append(getEmptyVolume()).append(" l)");
        return sb.toString();
    }
}
