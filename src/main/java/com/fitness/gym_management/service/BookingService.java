/**
 * gestionează rezervările membrilor la clasele fitness.
 * @author Drondoe Densia-Ionela
 * @version 10 Decembrie 2025
 */
package com.fitness.gym_management.service;

import com.fitness.gym_management.model.Booking;
import com.fitness.gym_management.model.FitnessClass;
import com.fitness.gym_management.model.Member;
import com.fitness.gym_management.model.TodoItem;
import com.fitness.gym_management.repository.BookingRepository;
import com.fitness.gym_management.repository.FitnessClassRepository;
import com.fitness.gym_management.repository.MemberRepository;
import com.fitness.gym_management.repository.TodoRepository;
import org.springframework.stereotype.Service;

import java.time.LocalDate;
import java.time.LocalTime;
import java.util.List;

@Service
public class BookingService {

    private final BookingRepository bookingRepo;
    private final MemberRepository memberRepo;
    private final FitnessClassRepository classRepo;
    private final TodoRepository todoRepo;

    public BookingService(BookingRepository bookingRepo, MemberRepository memberRepo,
                          FitnessClassRepository classRepo, TodoRepository todoRepo) {
        this.bookingRepo = bookingRepo;
        this.memberRepo = memberRepo;
        this.classRepo = classRepo;
        this.todoRepo = todoRepo;
    }

    /**
     * Creează o rezervare nouă.
     * Verifică dacă există deja o rezervare identică folosind equals().
     *
     * @throws IllegalArgumentException dacă rezervarea există deja
     */
    public void createBooking(Long memberId, Long classId,
                              LocalDate date, LocalTime time) {

        Member member = memberRepo.findById(memberId)
                .orElseThrow(() -> new IllegalArgumentException(" Membru inexistent!"));

        FitnessClass fc = classRepo.findById(classId)
                .orElseThrow(() -> new IllegalArgumentException(" Clasă inexistentă!"));

        // Creează obiectul booking pentru comparație
        Booking newBooking = new Booking();
        newBooking.setMember(member);
        newBooking.setFitnessClass(fc);
        newBooking.setDate(date);
        newBooking.setTime(time);

        // ⭐ AICI SE FOLOSEȘTE equals() - Verifică duplicate
        List<Booking> existingBookings = bookingRepo.findAll();
        for (Booking existing : existingBookings) {
            if (existing.equals(newBooking)) {
                throw new IllegalArgumentException(
                        " Ai deja o rezervare pentru această clasă la aceeași dată și oră!"
                );
            }
        }

        // Salvează booking
        bookingRepo.save(newBooking);

        // Generează automat Todo
        TodoItem todo = new TodoItem();
        todo.setMember(member);
        todo.setDescription("Programare la clasa: " + fc.getTitle());
        todo.setDate(date);
        todo.setTime(time);
        todoRepo.save(todo);

        System.out.println("✅ Rezervare creată cu succes!");
    }

    /**
     * Verifică dacă un membru are deja o rezervare pentru o anumită clasă.
     * Folosește equals() pentru comparație.
     */
    public boolean hasBooking(Member member, FitnessClass fitnessClass,
                              LocalDate date, LocalTime time) {
        List<Booking> bookings = bookingRepo.findAll();

        Booking searchBooking = new Booking();
        searchBooking.setMember(member);
        searchBooking.setFitnessClass(fitnessClass);
        searchBooking.setDate(date);
        searchBooking.setTime(time);

        // ⭐ AICI SE FOLOSEȘTE equals()
        return bookings.stream()
                .anyMatch(b -> b.equals(searchBooking));
    }

    /**
     * Returnează toate rezervările pentru un membru.
     */
    public List<Booking> getBookingsForMember(Long memberId) {
        Member member = memberRepo.findById(memberId).orElse(null);
        if (member == null) {
            throw new IllegalArgumentException(" Membru inexistent!");
        }

        // Filtrare folosind equals()
        return bookingRepo.findAll().stream()
                .filter(b -> b.getMember().equals(member))
                .toList();
    }
}