import java.util.ArrayList;
import java.util.List;

public class AssignmentTwo {
    public static void main(String[] args) {
        AssignmentTwo demo = new AssignmentTwo();
        
        // Run all part demonstrations
        demo.partThree();
        demo.partFourA();
        demo.partFourB();
        demo.partFive();
        demo.partSix();
        demo.partSeven();
    }

    // Part 3 Demonstration: Waiting Queue
    public void partThree() {
        System.out.println("==================================== PART 3: WAITING QUEUE ====================================");
        // Create operator
        Employee operator = new Employee("John", "Doe", 35, "EMP001", "Roller Coaster Operator");
        // Create ride
        Ride rollerCoaster = new Ride("Hyper Coaster", 20, operator, 4);
        
        // Add 5 visitors to queue
        List<Visitor> part3Visitors = new ArrayList<>();
        part3Visitors.add(new Visitor("Alice", "Smith", 28, "VIS001", "Standard"));
        part3Visitors.add(new Visitor("Bob", "Johnson", 32, "VIS002", "VIP"));
        part3Visitors.add(new Visitor("Charlie", "Brown", 19, "VIS003", "Standard"));
        part3Visitors.add(new Visitor("Diana", "Prince", 25, "VIS004", "Annual Pass"));
        part3Visitors.add(new Visitor("Ethan", "Hunt", 40, "VIS005", "VIP"));
        
        for (Visitor v : part3Visitors) {
            rollerCoaster.addVisitorToQueue(v);
        }
        
        // Print queue
        rollerCoaster.printQueue();
        
        // Remove one visitor
        rollerCoaster.removeVisitorFromQueue();
        
        // Print updated queue
        rollerCoaster.printQueue();
        System.out.println("===============================================================================================\n");
    }

    // Part 4A Demonstration: Ride History
    public void partFourA() {
        System.out.println("==================================== PART 4A: RIDE HISTORY ====================================");
        Ride thunderstorm = new Ride("Thunderstorm", 16, new Employee("Sarah", "Connor", 29, "EMP002", "Water Ride Operator"), 6);
        
        // Add 5 visitors to history
        List<Visitor> part4AVisitors = new ArrayList<>();
        part4AVisitors.add(new Visitor("Tom", "Cruise", 58, "VIS006", "VIP"));
        part4AVisitors.add(new Visitor("Sheryl", "Crow", 60, "VIS007", "Annual Pass"));
        part4AVisitors.add(new Visitor("Ben", "Affleck", 49, "VIS008", "Standard"));
        part4AVisitors.add(new Visitor("David", "Beckham", 48, "VIS009", "VIP"));
        part4AVisitors.add(new Visitor("Emma", "Watson", 33, "VIS010", "Annual Pass"));
        
        for (Visitor v : part4AVisitors) {
            thunderstorm.addVisitorToHistory(v);
        }
        
        // Check if a visitor exists
        thunderstorm.checkVisitorFromHistory(part4AVisitors.get(2)); // Ben Affleck
        thunderstorm.checkVisitorFromHistory(new Visitor("Fake", "Name", 99, "VIS999", "Standard"));
        
        // Print number of visitors
        thunderstorm.numberOfVisitors();
        
        // Print full history (uses Iterator)
        thunderstorm.printRideHistory();
        System.out.println("===============================================================================================\n");
    }

    // Part 4B Demonstration: Sorting Ride History
    public void partFourB() {
        System.out.println("==================================== PART 4B: SORTING HISTORY ====================================");
        Ride logFlume = new Ride("Log Flume", 12, new Employee("Mike", "Tyson", 57, "EMP003", "Family Ride Operator"), 4);
        
        // Add 5 unsorted visitors
        List<Visitor> part4BVisitors = new ArrayList<>();
        part4BVisitors.add(new Visitor("Zoe", "Saldana", 45, "VIS011", "Standard"));
        part4BVisitors.add(new Visitor("Adam", "Driver", 39, "VIS012", "VIP"));
        part4BVisitors.add(new Visitor("Zoe", "Kravitz", 34, "VIS013", "Annual Pass")); // Same last name as Zoe Saldana
        part4BVisitors.add(new Visitor("Chris", "Hemsworth", 39, "VIS014", "Standard"));
        part4BVisitors.add(new Visitor("Brie", "Larson", 34, "VIS015", "VIP"));
        
        for (Visitor v : part4BVisitors) {
            logFlume.addVisitorToHistory(v);
        }
        
        // Print unsorted history
        System.out.println("Unsorted Ride History:");
        logFlume.printRideHistory();
        
        // Sort using VisitorComparator
        logFlume.sortRideHistory(new VisitorComparator());
        
        // Print sorted history
        System.out.println("Sorted Ride History (Last Name ↑, Age ↓):");
        logFlume.printRideHistory();
        System.out.println("===============================================================================================\n");
    }

    // Part 5 Demonstration: Run One Cycle
    public void partFive() {
        System.out.println("==================================== PART 5: RUN RIDE CYCLE ====================================");
        Employee operator = new Employee("Jack", "Sparrow", 47, "EMP004", "Thrill Ride Operator");
        Ride dropTower = new Ride("Drop Tower", 10, operator, 3); // Max 3 riders per cycle
        
        // Add 10 visitors to queue
        List<Visitor> part5Visitors = new ArrayList<>();
        for (int i = 0; i < 10; i++) {
            part5Visitors.add(new Visitor(
                    "Visitor" + (i+1),
                    "Last" + (i+1),
                    20 + (i % 30),
                    "VIS" + String.format("%03d", 16 + i),
                    (i % 2 == 0) ? "Standard" : "VIP"
            ));
        }
        
        for (Visitor v : part5Visitors) {
            dropTower.addVisitorToQueue(v);
        }
        
        // Print initial queue
        System.out.println("Initial Waiting Queue:");
        dropTower.printQueue();
        
        // Run one cycle
        dropTower.runOneCycle();
        
        // Print queue after cycle
        System.out.println("Waiting Queue After Cycle:");
        dropTower.printQueue();
        
        // Print ride history (visitors who rode)
        System.out.println("Ride History After Cycle:");
        dropTower.printRideHistory();
        System.out.println("===============================================================================================\n");
    }

    // Part 6 Demonstration: Export to File
    public void partSix() {
        System.out.println("==================================== PART 6: EXPORT TO FILE ====================================");
        Ride FerrisWheel = new Ride("Giant Ferris Wheel", 30, new Employee("Mary", "Poppins", 50, "EMP005", "Observation Ride Operator"), 6);
        
        // Add 5 visitors to history
        List<Visitor> part6Visitors = new ArrayList<>();
        part6Visitors.add(new Visitor("George", "Clooney", 62, "VIS026", "VIP"));
        part6Visitors.add(new Visitor("Julia", "Roberts", 56, "VIS027", "Annual Pass"));
        part6Visitors.add(new Visitor("Leonardo", "DiCaprio", 49, "VIS028", "Standard"));
        part6Visitors.add(new Visitor("Meryl", "Streep", 74, "VIS029", "VIP"));
        part6Visitors.add(new Visitor("Brad", "Pitt", 59, "VIS030", "Annual Pass"));
        
        for (Visitor v : part6Visitors) {
            FerrisWheel.addVisitorToHistory(v);
        }
        
        // Export to CSV
        String exportPath = "ferris_wheel_history.csv";
        FerrisWheel.exportRideHistory(exportPath);
        System.out.println("===============================================================================================\n");
    }

    // Part 7 Demonstration: Import from File
    public void partSeven() {
        System.out.println("==================================== PART 7: IMPORT FROM FILE ====================================");
        Ride importedRide = new Ride("Imported Ferris Wheel", 30, new Employee("Mary", "Poppins", 50, "EMP005", "Observation Ride Operator"), 6);
        
        // Import from the file created in Part 6
        String importPath = "ferris_wheel_history.csv";
        importedRide.importRideHistory(importPath);
        
        // Verify import
        importedRide.numberOfVisitors();
        importedRide.printRideHistory();
        System.out.println("===============================================================================================\n");
    }
}