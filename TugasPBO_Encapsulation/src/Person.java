public class Person {
    // Private attributes (Encapsulation)
    private String name;
    private String address;

    // Constructor
    public Person(String name, String address) {
        this.name = name;
        this.address = address;
    }

    // Getter untuk name
    public String getName() {
        return name;
    }

    // Getter untuk address
    public String getAddress() {
        return address;
    }

    // Setter untuk address
    public void setAddress(String address) {
        this.address = address;
    }

    // toString method
    @Override
    public String toString() {
        return name + "(" + address + ")";
    }
}
