/**
 * interfață pentru accesul la antrenori.
 * @author Drondoe Densia-Ionela
 * @version 10 Decembrie 2025
 */
package com.fitness.gym_management.repository;

import com.fitness.gym_management.model.Trainer;
import org.springframework.data.jpa.repository.JpaRepository;

public interface TrainerRepository extends JpaRepository<Trainer, Long> {}
