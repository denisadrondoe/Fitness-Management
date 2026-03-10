/**
 * Clasa pentru clasele de fitness disponibile la sala de fitness.
 * @author Drondoe Denisa-Ionela
 * @version 10 Decembrie 2025
 */
package com.fitness.gym_management.model;

import jakarta.persistence.*;

import java.util.Objects;

@Entity
public class FitnessClass {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private String title;     // ex: Yoga, Spinning
    private String description;
    private String trainer;   // numele antrenorului
    private String room;      // sala unde se ține clasa

    public FitnessClass() {}

    // getters + setters

    public Long getId() { return id; }
    public void setId(Long id) { this.id = id; }
    public String getTitle() { return title; }
    public void setTitle(String title) { this.title = title; }
    public String getDescription() { return description; }
    public void setDescription(String description) { this.description = description; }
    public String getTrainer() { return trainer; }
    public void setTrainer(String trainer) { this.trainer = trainer; }
    public String getRoom() { return room; }
    public void setRoom(String room) { this.room = room; }
    @Override
    public boolean equals(Object o) {
        if (this == o) return true;
        if (o == null || getClass() != o.getClass()) return false;
        FitnessClass that = (FitnessClass) o;

        if (id != null && that.id != null) {
            return Objects.equals(id, that.id);
        }
        return Objects.equals(title, that.title) &&
                Objects.equals(room, that.room);
    }

    @Override
    public int hashCode() {
        return Objects.hash(title, room);
    }
    @Override
    public String toString() {
        return "FitnessClass{" +
                "id=" + id +
                ", title='" + title + '\'' +
                ", description='" + description + '\'' +
                ", trainer='" + trainer + '\'' +
                ", room='" + room + '\'' +
                '}';
    }
}
