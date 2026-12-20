# Gym lockers (OOP, Assignment 1)

Console program that gives lockers to students.

## Rules
1. A locker has a number (1, 2, 3, ...) and a size of 1-100 liters. A bag has the same range.
2. A student gets the smallest free locker that fits the bag. On equal sizes the smaller number wins. If nothing fits, the student is refused.
3. A student can have only one locker at a time.

## Classes (`src/`)
| Class | Job |
|---|---|
| `Student` | name and bag; the bag cannot change while it lies in a locker |
| `Locker` | number, size, owner; `isFree`, `put`, `take`, `getEmptySpace` |
| `LockerRoom` | array of lockers; `addLocker`, `put` (rules 2 and 3), `take`, totals for the report |
| `Main` | reads input, creates objects, calls methods, prints results (no rules inside) |
| `TestRunner` | 28 tests for Task 5 |

## Build and run
```bash
mkdir -p out
javac -d out src/*.java
java -cp out Main < inputs/task2.txt     # any input file
java -cp out TestRunner                  # tests
```

## Input format
```
6                      <- number of lockers
10 20 20 30 50 80      <- their sizes
put Aliya 15           <- commands: put <name> <bag>, take <name>, where <name>, status, report
```
Wrong input never crashes the program: it prints a line that starts with `Error:` and goes on.

## Task 4
```bash
./make_task4.sh 260903 > inputs/task4.txt     # use your own barcode
java -cp out Main < inputs/task4.txt
```
