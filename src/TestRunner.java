/**
 * Tests for Task 5. Run: java TestRunner
 * Every test starts with a new locker room, runs the "setup" commands,
 * then the checked command, and compares the answer with the expected text.
 */
public class TestRunner {
    private static final int[] SIX = {10, 20, 20, 30, 50, 80};
    private static int number = 0;
    private static int failed = 0;

    public static void main(String[] args) {
        // ---- normal cases
        command("normal", SIX, new String[]{}, "put Aliya 15", "Aliya -> locker 2 (20 l)");
        command("normal", SIX, new String[]{}, "put Dias 25", "Dias -> locker 4 (30 l)");
        command("normal", SIX, new String[]{"put Aliya 18"}, "put Erlan 18", "Erlan -> locker 3 (20 l)"); // tie: smaller number
        command("normal", SIX, new String[]{"put Aliya 15"}, "take Aliya", "Aliya took the bag from locker 2");
        command("normal", SIX, new String[]{"put Dias 25"}, "where Dias", "Dias: locker 4");
        command("normal", SIX, new String[]{"put Aliya 15", "take Aliya"}, "put Aliya 15", "Aliya -> locker 2 (20 l)"); // free again
        // ---- edge cases
        command("edge", SIX, new String[]{}, "put Aliya 20", "Aliya -> locker 2 (20 l)");   // bag fills the locker exactly
        command("edge", SIX, new String[]{}, "put Aliya 1", "Aliya -> locker 1 (10 l)");    // smallest bag
        command("edge", SIX, new String[]{}, "put Aliya 80", "Aliya -> locker 6 (80 l)");   // biggest locker
        command("edge", SIX, new String[]{}, "put Aliya 100", "Error: no free locker for Aliya"); // bigger than all lockers
        command("edge", new int[]{100}, new String[]{}, "put Aliya 100", "Aliya -> locker 1 (100 l)"); // limit 100
        command("edge", SIX, new String[]{"put A 10", "put B 20", "put C 20", "put D 30", "put E 50", "put F 80"},
                "put G 5", "Error: no free locker for G"); // all lockers are occupied
        // ---- wrong input
        command("wrong", SIX, new String[]{}, "put Erlan 120", "Error: a bag must have 1-100 l");
        command("wrong", SIX, new String[]{}, "put Erlan 0", "Error: a bag must have 1-100 l");
        command("wrong", SIX, new String[]{}, "put Erlan -7", "Error: a bag must have 1-100 l");
        command("wrong", SIX, new String[]{}, "put Erlan abc", "Error: a bag size must be a number");
        command("wrong", SIX, new String[]{}, "put Erlan", "Error: usage: put <name> <bagSize>");
        command("wrong", SIX, new String[]{"put Aliya 15"}, "put Aliya 5", "Error: Aliya already has a locker");
        command("wrong", SIX, new String[]{}, "take Bob", "Error: Bob has no locker");
        command("wrong", SIX, new String[]{}, "where Bob", "Error: Bob has no locker");
        command("wrong", SIX, new String[]{"put Aliya 15", "take Aliya"}, "take Aliya", "Error: Aliya has no locker");
        command("wrong", SIX, new String[]{}, "dance", "Error: unknown command \"dance\"");
        // ---- classes directly (wrong lockers, wrong students)
        direct("wrong", "new LockerRoom(6).addLocker(0)", "Error: a locker size must be 1-100",
                () -> new LockerRoom(6).addLocker(0));
        direct("wrong", "new LockerRoom(6).addLocker(101)", "Error: a locker size must be 1-100",
                () -> new LockerRoom(6).addLocker(101));
        direct("wrong", "new Student(\"Bob\", 0)", "Error: a bag must have 1-100 l",
                () -> new Student("Bob", 0));
        direct("wrong", "new LockerRoom(0)", "Error: the capacity must be 1-1000",
                () -> new LockerRoom(0));
        direct("wrong", "room with 1 place: addLocker(10) twice", "Error: the locker room is full",
                () -> { LockerRoom r = new LockerRoom(1); r.addLocker(10); r.addLocker(10); });
        direct("wrong", "student in a locker: setBagSize(5)", "Error: the bag of Ann is in a locker now",
                () -> { LockerRoom r = new LockerRoom(1); r.addLocker(10); Student s = new Student("Ann", 3); r.put(s); s.setBagSize(5); });

        System.out.println("SUMMARY\t" + (number - failed) + " of " + number + " passed");
    }

    private static LockerRoom newRoom(int[] sizes) {
        LockerRoom room = new LockerRoom(sizes.length);
        for (int size : sizes) {
            room.addLocker(size);
        }
        return room;
    }

    private static void command(String kind, int[] sizes, String[] setup, String command, String expected) {
        LockerRoom room = newRoom(sizes);
        StringBuilder input = new StringBuilder();
        if (sizes != SIX) {
            input.append("[lockers: ").append(java.util.Arrays.toString(sizes)).append("] ");
        }
        for (String line : setup) {
            Main.process(room, line);
            input.append(line).append("; ");
        }
        input.append(command);
        report(kind, input.toString(), expected, Main.process(room, command));
    }

    private static void direct(String kind, String input, String expected, Runnable action) {
        String actual;
        try {
            action.run();
            actual = "no error";
        } catch (IllegalArgumentException | IllegalStateException e) {
            actual = "Error: " + e.getMessage();
        }
        report(kind, input, expected, actual);
    }

    private static void report(String kind, String input, String expected, String actual) {
        number++;
        boolean ok = expected.equals(actual);
        if (!ok) {
            failed++;
        }
        System.out.println(number + "\t" + kind + "\t" + input + "\t" + expected + "\t" + actual + "\t" + (ok ? "PASS" : "FAIL"));
    }
}
