package L04_POJO_ArrayPayload;

public class Employee {
    private String name;
    private String role;

    public Employee() {} // Default constructor needed for deserialization

    public Employee(String name, String role) {
        this.name = name;
        this.role = role;
    }

    // Getters and Setters (required for Jackson/Gson serialization)
    public String getName() 
    { return name; }
    public void setName(String name) 
    { this.name = name; }

    public String getRole() 
    { return role; }
    public void setRole(String role) 
    { this.role = role; }
}
