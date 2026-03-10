/**
 * interfață pentru accesul la clasele fitness.
 * @author Drondoe Densia-Ionela
 * @version 10 Decembrie 2025
 */
package com.fitness.gym_management.repository;

import com.fitness.gym_management.model.FitnessClass;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface FitnessClassRepository extends JpaRepository<FitnessClass, Long> {
}