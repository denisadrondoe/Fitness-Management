/**
 * realizeaza legatura intre un membru si o clasa fitness.
 * @author Drondoe Densia-Ionela
 * @version 10 Decembrie 2025
 */
package com.fitness.gym_management.model;

import jakarta.persistence.*;

import java.time.LocalDate;
import java.time.LocalTime;
import java.util.Objects;

@Entity
public class Booking {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private LocalDate date;
    private LocalTime time;

    @ManyToOne
    @JoinColumn(name = "member_id")
    private Member member;

    @ManyToOne
    @JoinColumn(name = "class_id")
    private FitnessClass fitnessClass;

    public Booking() {}

    public Long getId() { return id; }

    public void setId(Long id) { this.id = id; }

    public LocalDate getDate() { return date; }

    public void setDate(LocalDate date) { this.date = date; }

    public LocalTime getTime() { return time; }

    public void setTime(LocalTime time) { this.time = time; }

    public Member getMember() { return member; }

    public void setMember(Member member) { this.member = member; }

    public FitnessClass getFitnessClass() { return fitnessClass; }

    public void setFitnessClass(FitnessClass fitnessClass) { this.fitnessClass = fitnessClass; }
    @Override
    public boolean equals(Object o) {
        if (this == o) return true;
        if (o == null || getClass() != o.getClass()) return false;
        Booking booking = (Booking) o;

        if (id != null && booking.id != null) {
            return Objects.equals(id, booking.id);
        }
        return Objects.equals(member, booking.member) &&
                Objects.equals(fitnessClass, booking.fitnessClass) &&
                Objects.equals(date, booking.date) &&
                Objects.equals(time, booking.time);
    }

    @Override
    public int hashCode() {
        return Objects.hash(
                member != null ? member.getId() : null,
                fitnessClass != null ? fitnessClass.getId() : null,
                date, time
        );
    }
    @Override
    public String toString() {
        return "Booking{" +
                "id=" + id +
                ", date=" + date +
                ", time=" + time +
                ", member=" + (member != null ? member.getId() : "null") +
                ", fitnessClass=" + (fitnessClass != null ? fitnessClass.getId() : "null") +
                '}';
    }
}
