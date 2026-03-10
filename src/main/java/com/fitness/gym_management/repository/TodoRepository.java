/**
 * interfață pentru accesul la TODO-uri.
 * @author Drondoe Densia-Ionela
 * @version 10 Decembrie 2025
 */
package com.fitness.gym_management.repository;

import com.fitness.gym_management.model.TodoItem;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;
import java.util.List;

@Repository
public interface TodoRepository extends JpaRepository<TodoItem, Long> {
    List<TodoItem> findByMemberId(Long memberId);

    // FILTRARE
    List<TodoItem> findByMemberIdAndCompleted(Long memberId, boolean completed);

    // SORTARE
    List<TodoItem> findByMemberIdOrderByDateDescTimeDesc(Long memberId);

    // STATISTICI
    long countByMemberIdAndCompleted(Long memberId, boolean completed);
}