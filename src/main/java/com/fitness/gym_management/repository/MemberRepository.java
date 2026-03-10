/**
 * interfață pentru accesul la datele membrilor.
 * @author Drondoe Densia-Ionela
 * @version 10 Decembrie 2025
 */
package com.fitness.gym_management.repository;

import com.fitness.gym_management.model.Member;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.Optional;

@Repository
public interface MemberRepository extends JpaRepository<Member, Long> {
    Optional<Member> findByUsername(String username); // ADĂUGAT
    Optional<Member> findByEmail(String email); // ADĂUGAT
}