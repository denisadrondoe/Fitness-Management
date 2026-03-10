package com.fitness.gym_management;

import com.fitness.gym_management.model.Booking;
import com.fitness.gym_management.model.FitnessClass;
import com.fitness.gym_management.model.Member;
import com.fitness.gym_management.repository.BookingRepository;
import com.fitness.gym_management.repository.FitnessClassRepository;
import com.fitness.gym_management.repository.MemberRepository;
import com.fitness.gym_management.repository.TodoRepository;
import com.fitness.gym_management.service.BookingService;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;

import java.time.LocalDate;
import java.time.LocalTime;
import java.util.List;
import java.util.Optional;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.Mockito.*;

@ExtendWith(MockitoExtension.class)
class BookingServiceTest {

    @Mock private BookingRepository bookingRepo;
    @Mock private MemberRepository memberRepo;
    @Mock private FitnessClassRepository classRepo;
    @Mock private TodoRepository todoRepo;

    @InjectMocks
    private BookingService bookingService;

    private Member testMember;
    private FitnessClass testClass;
    private LocalDate testDate;
    private LocalTime testTime;

    @BeforeEach
    void setUp() {
        testMember = new Member();
        testMember.setId(1L);

        testClass = new FitnessClass();
        testClass.setId(10L);
        testClass.setTitle("Yoga");

        testDate = LocalDate.now();
        testTime = LocalTime.of(10, 0);
    }

    @Test
    void testCreateBooking_ThrowsExceptionWhenDuplicate() {
        // Arrange
        // Spunem Mockito ce să returneze când Service-ul caută membrul și clasa
        when(memberRepo.findById(1L)).thenReturn(Optional.of(testMember));
        when(classRepo.findById(10L)).thenReturn(Optional.of(testClass));

        // Creăm o rezervare care deja "există" în baza de date simulată
        Booking existingBooking = new Booking();
        existingBooking.setMember(testMember);
        existingBooking.setFitnessClass(testClass);
        existingBooking.setDate(testDate);
        existingBooking.setTime(testTime);

        // Simulăm că baza de date returnează această listă care conține duplicatul
        when(bookingRepo.findAll()).thenReturn(List.of(existingBooking));

        // Act & Assert
        // Verificăm dacă metoda aruncă eroarea corectă
        IllegalArgumentException exception = assertThrows(IllegalArgumentException.class, () -> {
            bookingService.createBooking(1L, 10L, testDate, testTime);
        });

        assertTrue(exception.getMessage().contains("Ai deja o rezervare"));

        // Verificăm că NU s-a salvat nimic în repo din cauza erorii
        verify(bookingRepo, never()).save(any());
    }
}