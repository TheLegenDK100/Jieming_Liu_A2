public class Visitor extends Person {
    // Instance variables (2 required)
    private String visitorId;
    private String membershipType; // e.g., "Standard", "VIP", "Annual Pass"

    // Default constructor
    public Visitor() {
        super();
    }

    // Parameterized constructor (Person + Visitor attributes)
    public Visitor(String firstName, String lastName, int age, String visitorId, String membershipType) {
        super(firstName, lastName, age);
        this.visitorId = visitorId;
        this.membershipType = membershipType;
    }

    // Getters and Setters
    public String getVisitorId() {
        return visitorId;
    }

    public void setVisitorId(String visitorId) {
        this.visitorId = visitorId;
    }

    public String getMembershipType() {
        return membershipType;
    }

    public void setMembershipType(String membershipType) {
        this.membershipType = membershipType;
    }

    // Override toString for CSV export/import compatibility
    @Override
    public String toString() {
        return String.format("%s,%s,%d,%s,%s",
                getFirstName(), getLastName(), getAge(), visitorId, membershipType);
    }

    // Static method to create Visitor from CSV line (for import)
    public static Visitor fromCSV(String csvLine) {
        String[] parts = csvLine.split(",");
        if (parts.length != 5) {
            System.out.println("Invalid CSV format for Visitor.");
            return null;
        }
        return new Visitor(
                parts[0],
                parts[1],
                Integer.parseInt(parts[2]),
                parts[3],
                parts[4]
        );
    }
}