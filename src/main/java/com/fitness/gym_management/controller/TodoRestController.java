/**
 * REST Controller pentru testare cu Postman
 * @author Drondoe Denisa-Ionela
 * @version 26 Decembrie 2025
 */
package com.fitness.gym_management.controller;

import com.fitness.gym_management.model.TodoItem;
import com.fitness.gym_management.service.TodoService;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.HashMap;
import java.util.List;
import java.util.Map;

@RestController
@RequestMapping("/api/todos")
public class TodoRestController {

    private final TodoService todoService;

    public TodoRestController(TodoService todoService) {
        this.todoService = todoService;
    }

    @GetMapping("/{memberId}")
    public ResponseEntity<List<TodoItem>> getAllTodos(@PathVariable Long memberId) {
        return ResponseEntity.ok(todoService.getForMember(memberId));
    }

    @PostMapping
    public ResponseEntity<Map<String, String>> createTodo(
            @RequestParam Long memberId,
            @RequestParam String description) {
        try {
            todoService.addTodo(memberId, description);
            Map<String, String> response = new HashMap<>();
            response.put("message", "✅ TODO creat cu succes");
            response.put("status", "success");
            return ResponseEntity.ok(response);
        } catch (Exception e) {
            Map<String, String> error = new HashMap<>();
            error.put("message", e.getMessage());
            error.put("status", "error");
            return ResponseEntity.badRequest().body(error);
        }
    }

    @DeleteMapping("/{todoId}")
    public ResponseEntity<Map<String, String>> deleteTodo(@PathVariable Long todoId) {
        try {
            todoService.deleteTodo(todoId);
            Map<String, String> response = new HashMap<>();
            response.put("message", "✅ TODO șters");
            return ResponseEntity.ok(response);
        } catch (Exception e) {
            Map<String, String> error = new HashMap<>();
            error.put("message", e.getMessage());
            return ResponseEntity.badRequest().body(error);
        }
    }

    @PutMapping("/{todoId}/complete")
    public ResponseEntity<Map<String, String>> completeTodo(@PathVariable Long todoId) {
        try {
            todoService.completeTodo(todoId);
            return ResponseEntity.ok(Map.of("message", "✅ TODO completat"));
        } catch (Exception e) {
            return ResponseEntity.badRequest().body(Map.of("message", e.getMessage()));
        }
    }

    @GetMapping("/{memberId}/stats")
    public ResponseEntity<Map<String, Object>> getStats(@PathVariable Long memberId) {
        Map<String, Object> stats = new HashMap<>();
        stats.put("total", todoService.getForMember(memberId).size());
        stats.put("completed", todoService.countCompletedForMember(memberId));
        return ResponseEntity.ok(stats);
    }
}