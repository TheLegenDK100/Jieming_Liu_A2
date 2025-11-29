public abstract class Person {
    // Instance variables (3 required)
    private String firstName;
    private String lastName;
    private int age;

    // Default constructor
    public Person() {}

    // Parameterized constructor
    public Person(String firstName, String lastName, int age) {
        this.firstName = firstName;
        this.lastName = lastName;
        this.age = age;
    }

    // Getters and Setters
    public String getFirstName() {
        return firstName;
    }

    public void setFirstName(String firstName) {
        this.firstName = firstName;
    }

    public String getLastName() {
        return lastName;
    }

    public void setLastName(String lastName) {
        this.lastName = lastName;
    }

    public int getAge() {
        return age;
    }

    public void setAge(int age) {
        if (age > 0) {
            this.age = age;
        } else {
            System.out.println("Error: Age must be positive.");
        }
    }

    // Override toString for easy printing
    @Override
    public String toString() {
        return String.format("%s %s (Age: %d)", firstName, lastName, age);
    }
}