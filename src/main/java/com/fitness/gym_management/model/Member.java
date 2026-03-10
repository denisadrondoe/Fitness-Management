/**
 * Clasa pentru membri ai sălii de fitness.
 * @author Drondoe Denisa-Ionela
 * @version 20 Decembrie 2025
 */
package com.fitness.gym_management.model;

import jakarta.persistence.*;
import java.util.Objects;

@Entity
public class Member {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private String name;

    @Column(unique = true)
    private String email;

    private String password;

    @Column(unique = true)
    private String username;

    public Member() {}

    // Getters și Setters
    public Long getId() { return id; }
    public void setId(Long id) { this.id = id; }

    public String getName() { return name; }
    public void setName(String name) { this.name = name; }

    public String getEmail() { return email; }
    public void setEmail(String email) { this.email = email; }

    public String getPassword() { return password; }
    public void setPassword(String password) { this.password = password; }

    public String getUsername() { return username; }
    public void setUsername(String username) { this.username = username; }

    @Override
    public boolean equals(Object o) {
        if (this == o) return true;
        if (o == null || getClass() != o.getClass()) return false;

        Member member = (Member) o;

        // Dacă ambele au ID-uri, compară după ID
        if (id != null && member.id != null) {
            return Objects.equals(id, member.id);
        }

        // Altfel compară după username și email (câmpuri unique)
        return Objects.equals(username, member.username) &&
                Objects.equals(email, member.email);
    }

    /**
     * Generează codul hash pentru acest membru.
     * Folosește ID-ul dacă există, altfel username și email.
     *
     * @return codul hash al obiectului
     */
    @Override
    public int hashCode() {
        if (id != null) {
            return Objects.hash(id);
        }
        return Objects.hash(username, email);
    }

    /**
     * Returnează reprezentarea string a membrului.
     *
     * @return string cu informațiile membrului
     */
    @Override
    public String toString() {
        return "Member{" +
                "id=" + id +
                ", name='" + name + '\'' +
                ", username='" + username + '\'' +
                ", email='" + email + '\'' +
                '}';
    }
}