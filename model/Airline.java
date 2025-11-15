package model;

public class Airline {
    private int id;
    private String name;
    private String code;

    // Default constructor
    public Airline() {
    }

    public Airline(String name) {
        this.name = name;
        this.code = "";
    }

    public Airline(String name, String code) {
        this.name = name;
        this.code = code;
    }

    // Constructor with ID (for database retrieval)
    public Airline(int id, String name, String code) {
        this.id = id;
        this.name = name;
        this.code = code;
    }

    public int getId() { return id; }
    public String getName() { return name; }
    public String getCode() { return code; }

    public void setId(int id) { this.id = id; }
    public void setName(String name) { this.name = name; }
    public void setCode(String code) { this.code = code; }

    @Override
    public String toString() {
        return "Airline ID: " + id + ", Name: " + name + ", Code: " + code;
    }

    @Override
    public boolean equals(Object obj) {
        if (this == obj) return true;
        if (obj == null || getClass() != obj.getClass()) return false;
        Airline airline = (Airline) obj;
        return id == airline.id;
    }

    @Override
    public int hashCode() {
        return Integer.hashCode(id);
    }
}