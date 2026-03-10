/**
 * Clasa pentru antrenori ai sălii de fitness.
 * @author Drondoe Denisa-Ionela
 * @version 20 Decembrie 2025
 */
package com.fitness.gym_management.model;

import jakarta.persistence.*;
import java.util.Objects;

@Entity
public class Trainer {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private String name;
    private String speciality;

    public Trainer() {}

    // Getters și Setters
    public Long getId() { return id; }
    public void setId(Long id) { this.id = id; }

    public String getName() { return name; }
    public void setName(String name) { this.name = name; }

    public String getSpeciality() { return speciality; }
    public void setSpeciality(String speciality) { this.speciality = speciality; }

    /**
     * Compară acest antrenor cu un alt obiect pentru egalitate.
     * Doi antrenori sunt considerați egali dacă au același ID sau
     * același nume și specialitate.
     *
     * @param o obiectul cu care se face comparația
     * @return true dacă obiectele sunt egale, false altfel
     */
    @Override
    public boolean equals(Object o) {
        if (this == o) return true;
        if (o == null || getClass() != o.getClass()) return false;

        Trainer trainer = (Trainer) o;

        // Dacă ambele au ID-uri, compară după ID
        if (id != null && trainer.id != null) {
            return Objects.equals(id, trainer.id);
        }

        // Altfel compară după nume și specialitate
        return Objects.equals(name, trainer.name) &&
                Objects.equals(speciality, trainer.speciality);
    }

    /**
     * Generează codul hash pentru acest antrenor.
     * Folosește ID-ul dacă există, altfel numele și specialitatea.
     *
     * @return codul hash al obiectului
     */
    @Override
    public int hashCode() {
        if (id != null) {
            return Objects.hash(id);
        }
        return Objects.hash(name, speciality);
    }

    /**
     * Returnează reprezentarea string a antrenorului.
     *
     * @return string cu informațiile antrenorului
     */
    @Override
    public String toString() {
        return "Trainer{" +
                "id=" + id +
                ", name='" + name + '\'' +
                ", speciality='" + speciality + '\'' +
                '}';
    }
}