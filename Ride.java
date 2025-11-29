import java.io.*;
import java.util.*;

public class Ride implements RideInterface {
    // Instance variables (3 required + additional for functionality)
    private String rideName;
    private int maxCapacity; // Total capacity of the ride (not per cycle)
    private Employee operator; // Required: Employee type
    private Queue<Visitor> waitingQueue; // For Part 3 (FIFO)
    private LinkedList<Visitor> rideHistory; // For Part 4A
    private int maxRider; // For Part 5 (per cycle capacity)
    private int numOfCycles; // For Part 5 (cycle counter)

    // Default constructor
    public Ride() {
        this.waitingQueue = new LinkedList<>();
        this.rideHistory = new LinkedList<>();
        this.numOfCycles = 0;
    }

    // Parameterized constructor
    public Ride(String rideName, int maxCapacity, Employee operator, int maxRider) {
        this.rideName = rideName;
        this.maxCapacity = maxCapacity;
        this.operator = operator;
        this.maxRider = maxRider;
        this.waitingQueue = new LinkedList<>();
        this.rideHistory = new LinkedList<>();
        this.numOfCycles = 0;
    }

    // Getters and Setters
    public String getRideName() {
        return rideName;
    }

    public void setRideName(String rideName) {
        this.rideName = rideName;
    }

    public int getMaxCapacity() {
        return maxCapacity;
    }

    public void setMaxCapacity(int maxCapacity) {
        this.maxCapacity = maxCapacity;
    }

    public Employee getOperator() {
        return operator;
    }

    public void setOperator(Employee operator) {
        this.operator = operator;
    }

    public int getMaxRider() {
        return maxRider;
    }

    public void setMaxRider(int maxRider) {
        if (maxRider >= 1) {
            this.maxRider = maxRider;
        } else {
            System.out.println("Error: Max riders per cycle must be at least 1.");
        }
    }

    public int getNumOfCycles() {
        return numOfCycles;
    }

    // Part 3: Queue Management Methods
    @Override
    public void addVisitorToQueue(Visitor visitor) {
        if (visitor != null) {
            waitingQueue.add(visitor);
            System.out.printf("Success: Visitor %s %s (ID: %s) added to %s's waiting queue.%n",
                    visitor.getFirstName(), visitor.getLastName(), visitor.getVisitorId(), rideName);
        } else {
            System.out.println("Error: Cannot add null visitor to queue.");
        }
    }

    @Override
    public void removeVisitorFromQueue() {
        if (waitingQueue.isEmpty()) {
            System.out.printf("Error: %s's waiting queue is empty. Cannot remove visitor.%n", rideName);
        } else {
            Visitor removed = waitingQueue.poll();
            System.out.printf("Success: Visitor %s %s (ID: %s) removed from %s's waiting queue.%n",
                    removed.getFirstName(), removed.getLastName(), removed.getVisitorId(), rideName);
        }
    }

    @Override
    public void printQueue() {
        if (waitingQueue.isEmpty()) {
            System.out.printf("%s's waiting queue is empty.%n", rideName);
            return;
        }
        System.out.printf("%n--- %s's Waiting Queue (Size: %d) ---%n", rideName, waitingQueue.size());
        int position = 1;
        for (Visitor visitor : waitingQueue) {
            System.out.printf("%d. %s | Membership: %s%n",
                    position++, visitor.toString(), visitor.getMembershipType());
        }
        System.out.println("----------------------------------------%n");
    }

    // Part 4A: Ride History Methods
    @Override
    public void addVisitorToHistory(Visitor visitor) {
        if (visitor != null) {
            rideHistory.add(visitor);
            System.out.printf("Success: Visitor %s %s (ID: %s) added to %s's ride history.%n",
                    visitor.getFirstName(), visitor.getLastName(), visitor.getVisitorId(), rideName);
        } else {
            System.out.println("Error: Cannot add null visitor to history.");
        }
    }

    @Override
    public boolean checkVisitorFromHistory(Visitor visitor) {
        if (visitor == null) {
            System.out.println("Error: Cannot check null visitor in history.");
            return false;
        }
        boolean exists = rideHistory.contains(visitor);
        String status = exists ? "found" : "not found";
        System.out.printf("Visitor %s %s (ID: %s) %s in %s's ride history.%n",
                visitor.getFirstName(), visitor.getLastName(), visitor.getVisitorId(), status, rideName);
        return exists;
    }

    @Override
    public int numberOfVisitors() {
        int count = rideHistory.size();
        System.out.printf("%s's ride history has %d visitors.%n", rideName, count);
        return count;
    }

    @Override
    public void printRideHistory() {
        if (rideHistory.isEmpty()) {
            System.out.printf("%s's ride history is empty.%n", rideName);
            return;
        }
        System.out.printf("%n--- %s's Ride History (Total: %d) ---%n", rideName, rideHistory.size());
        Iterator<Visitor> iterator = rideHistory.iterator(); // Required: Use Iterator
        int index = 1;
        while (iterator.hasNext()) {
            Visitor visitor = iterator.next();
            System.out.printf("%d. %s | Membership: %s%n",
                    index++, visitor.toString(), visitor.getMembershipType());
        }
        System.out.println("----------------------------------------%n");
    }

    // Part 4B: Sort Ride History
    public void sortRideHistory(Comparator<Visitor> comparator) {
        if (comparator == null) {
            System.out.println("Error: Comparator cannot be null.");
            return;
        }
        Collections.sort(rideHistory, comparator);
        System.out.printf("Success: %s's ride history sorted.%n", rideName);
    }

    // Part 5: Run One Ride Cycle
    @Override
    public void runOneCycle() {
        // Check for operator
        if (operator == null) {
            System.out.printf("Error: %s cannot run - No operator assigned.%n", rideName);
            return;
        }
        // Check for waiting visitors
        if (waitingQueue.isEmpty()) {
            System.out.printf("Error: %s cannot run - No visitors in waiting queue.%n", rideName);
            return;
        }

        System.out.printf("%n--- Running %s Cycle #%d (Max Riders: %d) ---%n",
                rideName, numOfCycles + 1, maxRider);

        int ridersToBoard = Math.min(maxRider, waitingQueue.size());
        for (int i = 0; i < ridersToBoard; i++) {
            Visitor rider = waitingQueue.poll();
            addVisitorToHistory(rider); // Move from queue to history
        }

        numOfCycles++;
        System.out.printf("Success: %s Cycle #%d completed. %d visitors rode the ride.%n",
                rideName, numOfCycles, ridersToBoard);
    }

    // Part 6: Export Ride History to CSV
    public void exportRideHistory(String filePath) {
        if (rideHistory.isEmpty()) {
            System.out.printf("Error: Cannot export %s's history - No data available.%n", rideName);
            return;
        }

        try (BufferedWriter writer = new BufferedWriter(new FileWriter(filePath))) {
            for (Visitor visitor : rideHistory) {
                writer.write(visitor.toString());
                writer.newLine();
            }
            System.out.printf("Success: %s's ride history exported to %s.%n", rideName, filePath);
        } catch (IOException e) {
            System.out.printf("Error exporting history: %s%n", e.getMessage());
        }
    }

    // Part 7: Import Ride History from CSV
    public void importRideHistory(String filePath) {
        File file = new File(filePath);
        if (!file.exists()) {
            System.out.printf("Error: File %s not found.%n", filePath);
            return;
        }

        try (BufferedReader reader = new BufferedReader(new FileReader(filePath))) {
            String line;
            int importedCount = 0;
            while ((line = reader.readLine()) != null) {
                if (!line.isEmpty()) {
                    Visitor visitor = Visitor.fromCSV(line);
                    if (visitor != null) {
                        rideHistory.add(visitor);
                        importedCount++;
                    }
                }
            }
            System.out.printf("Success: Imported %d visitors to %s's ride history.%n", importedCount, rideName);
        } catch (IOException e) {
            System.out.printf("Error importing history: %s%n", e.getMessage());
        } catch (NumberFormatException e) {
            System.out.println("Error: Invalid age format in CSV file.");
        }
    }
}