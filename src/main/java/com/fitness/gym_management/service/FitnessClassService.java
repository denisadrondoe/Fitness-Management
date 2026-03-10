/**
 * gestionează clasele de fitness.
 * @author Drondoe Densia-Ionela
 * @version 10 Decembrie 2025
 */
package com.fitness.gym_management.service;

import com.fitness.gym_management.model.FitnessClass;
import com.fitness.gym_management.repository.FitnessClassRepository;
import org.springframework.stereotype.Service;
import java.util.List;

@Service
public class FitnessClassService {

    private final FitnessClassRepository classRepo;

    public FitnessClassService(FitnessClassRepository classRepo) {
        this.classRepo = classRepo;
    }

    public List<FitnessClass> findAll() {
        return classRepo.findAll();
    }
    public FitnessClass findById(Long id) {
        return classRepo.findById(id).orElse(null);
    }
}
