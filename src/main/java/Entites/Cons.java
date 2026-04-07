/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package Entites;

import java.time.LocalDate;

/**
 *
 * @author redaa
 */
public class Cons {
    private int id;
    private LocalDate date;
    private String description;
    private float prix;
    private Patient patient;
    private String categorie;

    public Cons(int id, LocalDate date, String description, float prix, Patient patient, String categorie) {
        this.id = id;
        this.date = date;
        this.description = description;
        this.prix = prix;
        this.patient = patient;
        this.categorie = categorie;
    }

    public int getId() {
        return id;
    }

    public LocalDate getDate() {
        return date;
    }

    public String getDescription() {
        return description;
    }

    public float getPrix() {
        return prix;
    }

    public Patient getPatient() {
        return patient;
    }

    public String getCategorie() {
        return categorie;
    }

    public void setId(int id) {
        this.id = id;
    }

    public void setDate(LocalDate date) {
        this.date = date;
    }

    public void setDescription(String description) {
        this.description = description;
    }

    public void setPrix(float prix) {
        this.prix = prix;
    }

    public void setPatient(Patient patient) {
        this.patient = patient;
    }

    public void setCategorie(String categorie) {
        this.categorie = categorie;
    }
}
