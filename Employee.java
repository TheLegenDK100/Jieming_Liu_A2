public class Employee extends Person {
    // Instance variables (2 required)
    private String employeeId;
    private String position; // e.g., "Roller Coaster Operator", "Safety Supervisor"

    // Default constructor
    public Employee() {
        super();
    }

    // Parameterized constructor (Person + Employee attributes)
    public Employee(String firstName, String lastName, int age, String employeeId, String position) {
        super(firstName, lastName, age);
        this.employeeId = employeeId;
        this.position = position;
    }

    // Getters and Setters
    public String getEmployeeId() {
        return employeeId;
    }

    public void setEmployeeId(String employeeId) {
        this.employeeId = employeeId;
    }

    public String getPosition() {
        return position;
    }

    public void setPosition(String position) {
        this.position = position;
    }

    // Override toString
    @Override
    public String toString() {
        return String.format("Employee [ID: %s, Name: %s, Position: %s]",
                employeeId, super.toString(), position);
    }
}