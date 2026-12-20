/**
 * A student with a bag. A student can have only one locker at a time (rule 3).
 */
public class Student {
    private static final int MIN_BAG = 1;
    private static final int MAX_BAG = 100;

    private String name;
    private int bagSize;
    private Locker locker; // the locker where the bag is now, or null

    public Student(String name, int bagSize) {
        if (name == null || name.trim().isEmpty()) {
            throw new IllegalArgumentException("a name must not be empty");
        }
        checkBagSize(bagSize);
        this.name = name.trim();
        this.bagSize = bagSize;
    }

    /** Changes the bag. It is not allowed while the bag lies in a locker. */
    public void setBagSize(int size) {
        checkBagSize(size);
        if (locker != null) {
            throw new IllegalStateException("the bag of " + name + " is in a locker now");
        }
        this.bagSize = size;
    }

    private static void checkBagSize(int size) {
        if (size < MIN_BAG || size > MAX_BAG) {
            throw new IllegalArgumentException("a bag must have " + MIN_BAG + "-" + MAX_BAG + " l");
        }
    }

    public String getName() {
        return name;
    }

    public int getBagSize() {
        return bagSize;
    }

    public Locker getLocker() {
        return locker;
    }

    /** Only Locker calls this (same package). */
    void setLocker(Locker locker) {
        this.locker = locker;
    }
}
