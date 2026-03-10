/**
 * afisează lista To-Do pentru un membru.
 * @author Drondoe Densia-Ionela
 * @version 26 Decembrie 2025
 */
package com.fitness.gym_management.controller;

import org.springframework.ui.Model;
import com.fitness.gym_management.service.TodoService;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;

@Controller
@RequestMapping("/todo")
public class TodoController {

    private final TodoService service;

    public TodoController(TodoService service) {
        this.service = service;
    }

    @GetMapping("/list")
    public String list(@RequestParam Long memberId, Model model) {
        model.addAttribute("todos", service.getForMember(memberId));
        return "todo/index";
    }
}
