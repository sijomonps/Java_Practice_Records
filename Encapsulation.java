public class Encapsulation {
    private String username;
    private int age;

    // Constructor
    public Encapsulation(String username, int age) {
        this.username = username;
        setAge(age); // Uses setter to apply validation logic
    }

    // 2. Getter method allows reading data safely
    public String getUsername() {
        return this.username;
    }

    // 3. Setter method allows changing data with strict business rules
    public void setAge(int newAge) {
        if (newAge >= 0 && newAge <= 120) { // Data Validation
            this.age = newAge;
        } else {
            System.out.println("Error: Invalid age entry.");
        }
    }

    public int getAge() {
        return this.age;
    }

}
