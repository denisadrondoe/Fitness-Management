/**
 * gestionează autentificarea și înregistrarea membrilor
 * @author Drondoe Densia-Ionela
 * @version 26 Decembrie 2025
 */
package com.fitness.gym_management.controller;

import com.fitness.gym_management.model.Member;
import com.fitness.gym_management.repository.MemberRepository;
import jakarta.servlet.http.HttpSession;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;

import java.util.Optional;

@Controller
public class AuthController {

    private final MemberRepository memberRepository;

    public AuthController(MemberRepository memberRepository) {
        this.memberRepository = memberRepository;
    }

    // Redirect root la login
    @GetMapping("/")
    public String root(HttpSession session) {
        Member member = (Member) session.getAttribute("loggedInMember");
        if (member != null) {
            System.out.println("✅ User already logged in: " + member.getName());
            return "redirect:/member/dashboard";
        }
        return "redirect:/login";
    }

    // Pagina de login
    @GetMapping("/login")
    public String loginPage(HttpSession session) {
        // Dacă utilizatorul este deja logat, redirect la dashboard
        Member member = (Member) session.getAttribute("loggedInMember");
        if (member != null) {
            System.out.println("✅ User already logged in, redirecting to dashboard");
            return "redirect:/member/dashboard";
        }
        return "login";
    }

    // Procesare login
    @PostMapping("/login")
    public String processLogin(@RequestParam String username,
                               @RequestParam String password,
                               HttpSession session,
                               Model model) {

        System.out.println("━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━");
        System.out.println("🔐 LOGIN ATTEMPT");
        System.out.println("Username: " + username);
        System.out.println("━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━");

        Optional<Member> memberOpt = memberRepository.findByUsername(username);

        if (memberOpt.isEmpty()) {
            System.out.println("❌ Member NOT FOUND for username: " + username);
            model.addAttribute("error", "Username sau parolă incorectă!");
            return "login";
        }

        Member member = memberOpt.get();
        System.out.println("✅ Member FOUND:");
        System.out.println("   - ID: " + member.getId());
        System.out.println("   - Name: " + member.getName());
        System.out.println("   - Username: " + member.getUsername());
        System.out.println("   - Email: " + member.getEmail());

        // Verificare parolă
        if (!member.getPassword().equals(password)) {
            System.out.println("❌ WRONG PASSWORD");
            System.out.println("   Expected: " + member.getPassword());
            System.out.println("   Received: " + password);
            model.addAttribute("error", "Username sau parolă incorectă!");
            return "login";
        }

        // Login REUȘIT
        System.out.println("✅ PASSWORD CORRECT - Login SUCCESSFUL!");
        session.setAttribute("loggedInMember", member);

        // Verificare că s-a salvat în sesiune
        Member checkMember = (Member) session.getAttribute("loggedInMember");
        if (checkMember != null) {
            System.out.println("✅ Session saved successfully!");
            System.out.println("   Session ID: " + session.getId());
            System.out.println("   Logged in member: " + checkMember.getName());
        } else {
            System.out.println("❌ ERROR: Session NOT saved!");
        }

        System.out.println("➡️  Redirecting to: /member/dashboard");
        System.out.println("━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━\n");

        return "redirect:member/dashboard";
    }

    // Logout
    @GetMapping("/logout")
    public String logout(HttpSession session) {
        Member member = (Member) session.getAttribute("loggedInMember");
        if (member != null) {
            System.out.println("👋 Logout: " + member.getName());
        }
        session.invalidate();
        System.out.println("✅ Session invalidated");
        return "redirect:/login";
    }

    // Pagina de înregistrare
    @GetMapping("/register")
    public String registerPage() {
        return "register";
    }

    // Procesare înregistrare
    @PostMapping("/register")
    public String processRegister(@RequestParam String name,
                                  @RequestParam String username,
                                  @RequestParam String email,
                                  @RequestParam String password,
                                  Model model) {

        System.out.println("📝 REGISTER ATTEMPT");
        System.out.println("   Name: " + name);
        System.out.println("   Username: " + username);
        System.out.println("   Email: " + email);

        // Verifică dacă username-ul există deja
        if (memberRepository.findByUsername(username).isPresent()) {
            System.out.println("❌ Username already exists!");
            model.addAttribute("error", "Username-ul există deja!");
            return "register";
        }

        // Verifică dacă email-ul există deja
        if (memberRepository.findByEmail(email).isPresent()) {
            System.out.println("❌ Email already exists!");
            model.addAttribute("error", "Email-ul este deja înregistrat!");
            return "register";
        }

        // Creează membru nou
        Member newMember = new Member();
        newMember.setName(name);
        newMember.setUsername(username);
        newMember.setEmail(email);
        newMember.setPassword(password);

        memberRepository.save(newMember);
        System.out.println("✅ New member registered successfully!");
        System.out.println("   ID: " + newMember.getId());

        return "redirect:/login?registered=true";
    }
}