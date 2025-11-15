
package model;

public class Passenger {
    private static int counter = 1;
    private final int id;
    private final String name;
    private final String email;
    private final String phone;
    private String passportNumber;

    public Passenger(String name, String email, String phone) {
        this.id = counter++;
        this.name = name;
        this.email = email;
        this.phone = phone;
        this.passportNumber = "";
    }

    public Passenger(String name, String email, String phone, String passportNumber) {
        this.id = counter++;
        this.name = name;
        this.email = email;
        this.phone = phone;
        this.passportNumber = passportNumber;
    }

    public int getId() { return id; }
    public String getName() { return name; }
    public String getEmail() { return email; }
    public String getPhone() { return phone; }
    public String getPassportNumber() { return passportNumber; }

    public void setPassportNumber(String passportNumber) { this.passportNumber = passportNumber; }

    @Override
    public String toString() {
        return "Passenger ID: " + id + ", Name: " + name + ", Email: " + email +
               ", Phone: " + phone + ", Passport: " + passportNumber;
    }
}
