/**
 * One locker of the gym. It has a number, a size and (maybe) an owner.
 */
public class Locker {
    private static final int MIN_SIZE = 1;
    private static final int MAX_SIZE = 100;

    private int number;
    private int size;
    private Student owner; // null means the locker is free

    public Locker(int number, int size) {
        if (number < 1) {
            throw new IllegalArgumentException("a locker number must be 1 or more");
        }
        if (size < MIN_SIZE || size > MAX_SIZE) {
            throw new IllegalArgumentException("a locker size must be " + MIN_SIZE + "-" + MAX_SIZE);
        }
        this.number = number;
        this.size = size;
    }

    public boolean isFree() {
        return owner == null;
    }

    /** True if the bag of the student is not bigger than the locker. */
    public boolean fits(Student student) {
        return student.getBagSize() <= size;
    }

    public void put(Student student) {
        if (student == null) {
            throw new IllegalArgumentException("a student must not be null");
        }
        if (!isFree()) {
            throw new IllegalStateException("locker " + number + " is not free");
        }
        if (student.getLocker() != null) {
            throw new IllegalStateException(student.getName() + " already has a locker");
        }
        if (!fits(student)) {
            throw new IllegalArgumentException("the bag does not fit into locker " + number);
        }
        owner = student;
        student.setLocker(this);
    }

    /** Frees the locker and returns the student who owned it. */
    public Student take() {
        if (isFree()) {
            throw new IllegalStateException("locker " + number + " is already free");
        }
        Student old = owner;
        owner = null;
        old.setLocker(null);
        return old;
    }

    /** Empty space: the size minus the bag. A free locker is empty completely. */
    public int getEmptySpace() {
        if (isFree()) {
            return size;
        }
        return size - owner.getBagSize();
    }

    public int getNumber() {
        return number;
    }

    public int getSize() {
        return size;
    }

    public Student getOwner() {
        return owner;
    }

    /** Short line: "Locker 4 (30 l): Dias, bag 25 l". */
    @Override
    public String toString() {
        String text = "Locker " + number + " (" + size + " l): ";
        if (isFree()) {
            return text + "free";
        }
        return text + owner.getName() + ", bag " + owner.getBagSize() + " l";
    }

    /** Line for the report: the same plus the empty space. */
    public String toReportString() {
        if (isFree()) {
            return toString();
        }
        return toString() + ", empty " + getEmptySpace() + " l";
    }
}
