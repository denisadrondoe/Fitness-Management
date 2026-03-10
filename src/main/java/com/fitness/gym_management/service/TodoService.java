/**
 * gestionează activitățile To-Do ale membrilor.
 * @author Drondoe Densia-Ionela
 * @version 10 Decembrie 2025
 */
package com.fitness.gym_management.service;

import com.fitness.gym_management.model.Member;
import com.fitness.gym_management.model.TodoItem;
import com.fitness.gym_management.repository.MemberRepository;
import com.fitness.gym_management.repository.TodoRepository;
import org.springframework.stereotype.Service;

import java.time.LocalDate;
import java.time.LocalTime;
import java.util.HashSet;
import java.util.List;
import java.util.Set;

@Service
public class TodoService {

    private final TodoRepository todoRepo;
    private final MemberRepository memberRepo;

    public TodoService(TodoRepository todoRepo, MemberRepository memberRepo) {
        this.todoRepo = todoRepo;
        this.memberRepo = memberRepo;
    }

    public List<TodoItem> getForMember(Long memberId) {
        return todoRepo.findByMemberId(memberId);
    }

    /**
     * Adaugă un TODO nou cu verificare de duplicate.
     * Folosește equals() pentru a verifica dacă TODO-ul există deja.
     */
    public void addTodo(Long memberId, String description) {
        // VALIDĂRI
        if (description == null || description.trim().isEmpty()) {
            throw new IllegalArgumentException(" Descrierea nu poate fi goală!");
        }
        if (description.length() > 500) {
            throw new IllegalArgumentException(" Descrierea este prea lungă (max 500 caractere)!");
        }

        Member member = memberRepo.findById(memberId)
                .orElseThrow(() -> new IllegalArgumentException(" Membru inexistent!"));

        // Creează TODO nou
        TodoItem newTodo = new TodoItem();
        newTodo.setMember(member);
        newTodo.setDescription(description.trim());
        newTodo.setDate(LocalDate.now());
        newTodo.setTime(LocalTime.now());

        // ⭐ VERIFICARE DUPLICATE folosind equals()
        List<TodoItem> existingTodos = todoRepo.findByMemberId(memberId);
        for (TodoItem existing : existingTodos) {
            if (existing.equals(newTodo)) {
                throw new IllegalArgumentException(
                        "❌ Ai deja un TODO identic în listă!"
                );
            }
        }

        todoRepo.save(newTodo);
        System.out.println("✅ TODO adăugat cu succes!");
    }

    public void deleteTodo(Long todoId) {
        if (!todoRepo.existsById(todoId)) {
            throw new IllegalArgumentException(" Activitatea nu există!");
        }
        todoRepo.deleteById(todoId);
    }

    public void completeTodo(Long todoId) {
        TodoItem todo = todoRepo.findById(todoId)
                .orElseThrow(() -> new IllegalArgumentException(" Activitatea nu există!"));

        // Nu adăugăm ✅ dacă deja există
        if (!todo.getDescription().contains("✅")) {
            todo.setDescription(todo.getDescription() + " ✅");
        }
        todo.setCompleted(true);
        todoRepo.save(todo);
    }

    public List<TodoItem> getCompletedForMember(Long memberId) {
        return todoRepo.findByMemberIdAndCompleted(memberId, true);
    }

    public List<TodoItem> getIncompleteForMember(Long memberId) {
        return todoRepo.findByMemberIdAndCompleted(memberId, false);
    }

    public List<TodoItem> getForMemberSorted(Long memberId) {
        return todoRepo.findByMemberIdOrderByDateDescTimeDesc(memberId);
    }

    public long countCompletedForMember(Long memberId) {
        return todoRepo.countByMemberIdAndCompleted(memberId, true);
    }

    /**
     * Returnează TODO-urile unice pentru un membru.
     * Folosește HashSet care utilizează automat hashCode() și equals().
     */
    public Set<TodoItem> getUniqueTodosForMember(Long memberId) {
        List<TodoItem> todos = todoRepo.findByMemberId(memberId);

        // ⭐ HashSet folosește automat hashCode() și equals()
        // pentru a elimina duplicate-urile
        return new HashSet<>(todos);
    }

    /**
     * Verifică dacă un TODO specific există pentru un membru.
     * Folosește equals() pentru comparație.
     */
    public boolean todoExists(Long memberId, String description,
                              LocalDate date, LocalTime time) {
        Member member = memberRepo.findById(memberId).orElse(null);
        if (member == null) return false;

        TodoItem searchTodo = new TodoItem();
        searchTodo.setMember(member);
        searchTodo.setDescription(description);
        searchTodo.setDate(date);
        searchTodo.setTime(time);

        List<TodoItem> todos = todoRepo.findByMemberId(memberId);

        // ⭐ AICI SE FOLOSEȘTE equals()
        return todos.stream()
                .anyMatch(t -> t.equals(searchTodo));
    }
    public void updateTodo(Long todoId, String newDescription) {
        if (newDescription == null || newDescription.trim().isEmpty()) {
            throw new IllegalArgumentException("❌ Descrierea nu poate fi goală!");
        }

        TodoItem todo = todoRepo.findById(todoId)
                .orElseThrow(() -> new IllegalArgumentException("❌ Activitatea nu există!"));

        todo.setDescription(newDescription.trim());
        todoRepo.save(todo);
    }
}