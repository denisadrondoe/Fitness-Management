/**
 * gestionează operațiile disponibile membrilor autentificați
 * @author Drondoe Densia-Ionela
 * @version 26 Decembrie 2025
 */
package com.fitness.gym_management.controller;

import com.fitness.gym_management.model.Member;
import com.fitness.gym_management.model.TodoItem;
import com.fitness.gym_management.service.BookingService;
import com.fitness.gym_management.service.FitnessClassService;
import com.fitness.gym_management.service.TodoService;
import jakarta.servlet.http.HttpSession;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;

import java.time.LocalDate;
import java.time.LocalTime;
import java.util.List;

@Controller
@RequestMapping("/member")
public class MemberController {

    private final FitnessClassService classService;
    private final BookingService bookingService;
    private final TodoService todoService;

    public MemberController(FitnessClassService classService,
                            BookingService bookingService,
                            TodoService todoService) {
        this.classService = classService;
        this.bookingService = bookingService;
        this.todoService = todoService;
    }

    // Verificare autentificare
    private Member getLoggedInMember(HttpSession session) {
        return (Member) session.getAttribute("loggedInMember");
    }

    @GetMapping("/dashboard")
    public String dashboard(HttpSession session, Model model) {
        Member member = getLoggedInMember(session);
        if (member == null) {
            return "redirect:/login"; //daca nu e logat trimite la login
        }

        model.addAttribute("member", member);
        model.addAttribute("classes", classService.findAll());
        return "member/dashboard";
    }

    @GetMapping("/booking")
    public String showBookingForm(@RequestParam Long classId,
                                  HttpSession session,
                                  Model model) {
        Member member = getLoggedInMember(session);
        if (member == null) {
            return "redirect:/login";
        }
        model.addAttribute("member", member); // ADAUGĂ ASTA
        model.addAttribute("classId", classId);
        return "member/booking";
    }

    @PostMapping("/createBooking")
    public String createBooking(@RequestParam Long classId,
                                @RequestParam String date,
                                @RequestParam String time,
                                HttpSession session,
                                Model model) {
        Member member = getLoggedInMember(session);
        if (member == null) {
            return "redirect:/login";
        }

        try {
            // Încercăm să creăm rezervarea
            bookingService.createBooking(member.getId(), classId,
                    LocalDate.parse(date),
                    LocalTime.parse(time));

            return "redirect:/member/todo";

        } catch (IllegalArgumentException e) {
            // Dacă BookingService aruncă eroarea de duplicat:
            // 1. Punem mesajul de eroare în model ca să-l vedem în pagină
            model.addAttribute("error", e.getMessage());

            // 2. Trimitem utilizatorul înapoi la formularul de rezervare, nu la eroarea 500
            model.addAttribute("member", member);
            model.addAttribute("classId", classId);
            return "member/booking";
        }
    }

    @GetMapping("/todo")
    public String todoList(HttpSession session,
                           @RequestParam(required = false) String filter,
                           @RequestParam(required = false) String sort,
                           Model model) {

        Member member = getLoggedInMember(session);
        if (member == null) {
            return "redirect:/login";
        }

        List<TodoItem> todos;

        // APLICARE FILTRE
        if ("completed".equals(filter)) {
            todos = todoService.getCompletedForMember(member.getId());
        } else if ("incomplete".equals(filter)) {
            todos = todoService.getIncompleteForMember(member.getId());
        } else if ("sorted".equals(sort)) {
            todos = todoService.getForMemberSorted(member.getId());
        } else {
            todos = todoService.getForMember(member.getId());
        }

        model.addAttribute("todos", todos);
        model.addAttribute("memberId", member.getId());
        model.addAttribute("member", member);
        model.addAttribute("completedCount", todoService.countCompletedForMember(member.getId()));
        model.addAttribute("currentFilter", filter);

        return "todo/index";
    }

    @PostMapping("/todo/add")
    public String addTodo(@RequestParam String description,
                          HttpSession session) {
        Member member = getLoggedInMember(session);
        if (member == null) {
            return "redirect:/login";
        }

        todoService.addTodo(member.getId(), description);
        return "redirect:/member/todo";
    }

    @PostMapping("/todo/delete")
    public String deleteTodo(@RequestParam Long todoId,
                             HttpSession session) {
        Member member = getLoggedInMember(session);
        if (member == null) {
            return "redirect:/login";
        }

        todoService.deleteTodo(todoId);
        return "redirect:/member/todo";
    }

    @PostMapping("/todo/complete")
    public String completeTodo(@RequestParam Long todoId,
                               HttpSession session) {
        Member member = getLoggedInMember(session);
        if (member == null) {
            return "redirect:/login";
        }

        todoService.completeTodo(todoId);
        return "redirect:/member/todo";
    }
    @PostMapping("/todo/edit")
    public String editTodo(@RequestParam Long todoId,
                           @RequestParam String description,
                           HttpSession session) {
        Member member = getLoggedInMember(session);
        if (member == null) return "redirect:/login";

        todoService.updateTodo(todoId, description);
        return "redirect:/member/todo";
    }
}