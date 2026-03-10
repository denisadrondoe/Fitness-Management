/**
 * gestionează pagina de start a aplicației
 * @author Drondoe Densia-Ionela
 * @version 26 Decembrie 2025
 */
package com.fitness.gym_management.controller;

import com.fitness.gym_management.model.Member;
import jakarta.servlet.http.HttpSession;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.GetMapping;

@Controller
public class HomeController {

    @GetMapping("/home")
    public String home(HttpSession session) {
        Member member = (Member) session.getAttribute("loggedInMember");

        if (member != null) {
            return "redirect:/member/dashboard";
        }

        return "redirect:/login";
    }
}