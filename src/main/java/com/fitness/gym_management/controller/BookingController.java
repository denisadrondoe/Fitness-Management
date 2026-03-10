/**
 * gestionează crearea rezervărilor la o clasa fitness
 * @author Drondoe Densia-Ionela
 * @version 17 Decembrie 2025
 */
package com.fitness.gym_management.controller;

import com.fitness.gym_management.service.BookingService;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;

import java.time.LocalDate;
import java.time.LocalTime;

@Controller
@RequestMapping("/booking")
public class BookingController {

    private final BookingService bookingService;

    public BookingController(BookingService bookingService) {
        this.bookingService = bookingService;
    }

    @PostMapping("/create")
    public String create(@RequestParam Long memberId,
                         @RequestParam Long classId,
                         @RequestParam String date,
                         @RequestParam String time) {

        bookingService.createBooking(
                memberId,
                classId,
                LocalDate.parse(date),
                LocalTime.parse(time)
        );

        return "redirect:/todo/list?memberId=" + memberId;
    }
}
