package com.fitness.gym_management;

import com.fitness.gym_management.model.Member;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

class MemberTest {

    @Test
    @DisplayName("Doi membri ar trebui să fie egali dacă au același ID")
    void testEqualsById() {
        // Arrange
        Member m1 = new Member();
        m1.setId(1L);
        m1.setName("Andrei");

        Member m2 = new Member();
        m2.setId(1L); // Același ID
        m2.setName("Marius"); // Nume diferit, dar ID-ul decide

        // Act & Assert
        assertEquals(m1, m2, "Membrii cu același ID trebuie să fie egali conform logicii din clasă");
    }

    @Test
    @DisplayName("Doi membri fără ID ar trebui să fie egali dacă au același email și username")
    void testEqualsByBusinessKeys() {
        // Arrange
        Member m1 = new Member();
        m1.setUsername("fitness_fan");
        m1.setEmail("contact@gym.ro");

        Member m2 = new Member();
        m2.setUsername("fitness_fan");
        m2.setEmail("contact@gym.ro");

        // Act & Assert
        assertTrue(m1.equals(m2), "Membrii fără ID trebuie să fie egali dacă au username și email identice");
    }

    @Test
    @DisplayName("Doi membri cu date diferite nu ar trebui să fie egali")
    void testNotEquals() {
        // Arrange
        Member m1 = new Member();
        m1.setId(1L);

        Member m2 = new Member();
        m2.setId(2L);

        // Act & Assert
        assertNotEquals(m1, m2, "Membrii cu ID-uri diferite nu trebuie să fie egali");
    }
}