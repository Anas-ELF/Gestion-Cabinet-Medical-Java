package Entites;

public class Cat {
    private int id;
    private String designation;
    private String description;

    public Cat() {}

    public Cat(int id, String designation, String description) {
        this.id = id;
        this.designation = designation;
        this.description = description;
    }

    // Getters et Setters
    public int getId() { return id; }
    public void setId(int id) { this.id = id; }

    public String getDesignation() { return designation; }
    public void setDesignation(String designation) { this.designation = designation; }

    public String getDescription() { return description; }
    public void setDescription(String description) { this.description = description; }
}