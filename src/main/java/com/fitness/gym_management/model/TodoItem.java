/**
 * Clasa pentru a gestiona sarcinile membrilor..
 * @author Drondoe Denisa-Ionela
 * @version 20 Decembrie 2025
 */
package com.fitness.gym_management.model;

import jakarta.persistence.*;
import java.time.LocalDate;
import java.time.LocalTime;
import java.util.Objects;

@Entity
public class TodoItem {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private String description;
    private LocalDate date;
    private LocalTime time;

    // NOU: Status pentru TODO
    private boolean completed = false;

    @ManyToOne
    @JoinColumn(name = "member_id")
    private Member member;

    public TodoItem() {}

    // Getters și Setters
    public Long getId() { return id; }
    public void setId(Long id) { this.id = id; }

    public String getDescription() { return description; }
    public void setDescription(String description) { this.description = description; }

    public LocalDate getDate() { return date; }
    public void setDate(LocalDate date) { this.date = date; }

    public LocalTime getTime() { return time; }
    public void setTime(LocalTime time) { this.time = time; }

    public boolean isCompleted() { return completed; }
    public void setCompleted(boolean completed) { this.completed = completed; }

    public Member getMember() { return member; }
    public void setMember(Member member) { this.member = member; }
    @Override
    public boolean equals(Object o) {
        if (this == o) return true;
        if (o == null || getClass() != o.getClass()) return false;
        TodoItem todoItem = (TodoItem) o;

        if (id != null && todoItem.id != null) {
            return Objects.equals(id, todoItem.id);
        }
        return Objects.equals(member, todoItem.member) &&
                Objects.equals(description, todoItem.description) &&
                Objects.equals(date, todoItem.date) &&
                Objects.equals(time, todoItem.time);
    }

    @Override
    public int hashCode() {
        return Objects.hash(
                member != null ? member.getId() : null,
                description, date, time
        );
    }
    @Override
    public String toString() {
        return "TodoItem{" +
                "id=" + id +
                ", description='" + description + '\'' +
                ", date=" + date +
                ", time=" + time +
                ", completed=" + completed +
                ", member=" + (member != null ? member.getId() : "null") +
                '}';
    }
}