import java.util.Scanner;

/**
 * Console program. Main only reads the data, creates objects,
 * calls their methods and prints the results. No rules here.
 *
 * Input: line 1 - number of lockers, line 2 - their sizes, then commands:
 *   put <name> <bagSize> | take <name> | where <name> | status | report
 */
public class Main {

    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        LockerRoom room = readRoom(scanner);
        if (room == null) {
            return; // the input ended before the lockers were read
        }
        System.out.println(room.status());
        while (scanner.hasNextLine()) {
            String line = scanner.nextLine().trim();
            if (!line.isEmpty()) {
                System.out.println(process(room, line));
            }
        }
    }

    /** Reads the number of lockers and their sizes. Wrong values give "Error:" lines. */
    private static LockerRoom readRoom(Scanner scanner) {
        LockerRoom room = null;
        while (room == null) {
            String line = nextNonEmptyLine(scanner);
            if (line == null) {
                return null;
            }
            Integer capacity = parseNumber(line);
            if (capacity == null) {
                System.out.println("Error: the number of lockers must be a number");
                continue;
            }
            try {
                room = new LockerRoom(capacity);
            } catch (IllegalArgumentException e) {
                System.out.println("Error: " + e.getMessage());
            }
        }
        String sizesLine = nextNonEmptyLine(scanner);
        if (sizesLine == null) {
            return room;
        }
        for (String word : sizesLine.split("\\s+")) {
            Integer size = parseNumber(word);
            if (size == null) {
                System.out.println("Error: a locker size must be a number");
                continue;
            }
            try {
                room.addLocker(size);
            } catch (IllegalArgumentException | IllegalStateException e) {
                System.out.println("Error: " + e.getMessage());
            }
        }
        return room;
    }

    private static String nextNonEmptyLine(Scanner scanner) {
        while (scanner.hasNextLine()) {
            String line = scanner.nextLine().trim();
            if (!line.isEmpty()) {
                return line;
            }
        }
        return null;
    }

    /** Runs one command and returns the text to print. Never throws for bad input. */
    static String process(LockerRoom room, String line) {
        String[] words = line.trim().split("\\s+");
        String command = words[0].toLowerCase();
        try {
            switch (command) {
                case "put": {
                    if (words.length != 3) {
                        return "Error: usage: put <name> <bagSize>";
                    }
                    Integer size = parseNumber(words[2]);
                    if (size == null) {
                        return "Error: a bag size must be a number";
                    }
                    Student student = new Student(words[1], size);
                    Locker locker = room.put(student);
                    return student.getName() + " -> locker " + locker.getNumber() + " (" + locker.getSize() + " l)";
                }
                case "take": {
                    if (words.length != 2) {
                        return "Error: usage: take <name>";
                    }
                    Locker locker = room.take(words[1]);
                    return words[1] + " took the bag from locker " + locker.getNumber();
                }
                case "where": {
                    if (words.length != 2) {
                        return "Error: usage: where <name>";
                    }
                    return words[1] + ": locker " + room.find(words[1]).getNumber();
                }
                case "status":
                    return room.status();
                case "report":
                    return room.report();
                default:
                    return "Error: unknown command \"" + words[0] + "\"";
            }
        } catch (IllegalArgumentException | IllegalStateException e) {
            return "Error: " + e.getMessage();
        }
    }

    /** Returns the number, or null if the text is not an int. */
    private static Integer parseNumber(String text) {
        try {
            return Integer.parseInt(text);
        } catch (NumberFormatException e) {
            return null;
        }
    }
}
