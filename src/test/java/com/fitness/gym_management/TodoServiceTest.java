package com.fitness.gym_management;

import com.fitness.gym_management.model.Member;
import com.fitness.gym_management.model.TodoItem;
import com.fitness.gym_management.repository.MemberRepository;
import com.fitness.gym_management.repository.TodoRepository;
import com.fitness.gym_management.service.TodoService;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;

import java.util.Optional;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.Mockito.*;

@ExtendWith(MockitoExtension.class) // Permite folosirea @Mock
class TodoServiceTest {

    @Mock
    private TodoRepository todoRepo;

    @Mock
    private MemberRepository memberRepo;

    @InjectMocks
    private TodoService todoService; // Injectează mock-urile de mai sus aici

    private Member testMember;

    @BeforeEach
    void setUp() {
        testMember = new Member();
        testMember.setId(1L);
        testMember.setName("Test User");
    }

    @Test
    void testAddTodo_Succes() {
        // Arrange
        String desc = "Merg la sala";
        when(memberRepo.findById(1L)).thenReturn(Optional.of(testMember));

        // Act
        assertDoesNotThrow(() -> todoService.addTodo(1L, desc));

        // Assert
        verify(todoRepo, times(1)).save(any(TodoItem.class));
    }

    @Test
    void testAddTodo_DescrierePreaLunga_AruncaExceptie() {
        // Arrange
        String descriereLunga = "a".repeat(501);

        // Act & Assert
        Exception exception = assertThrows(IllegalArgumentException.class, () -> {
            todoService.addTodo(1L, descriereLunga);
        });

        assertEquals("❌ Descrierea este prea lungă (max 500 caractere)!", exception.getMessage());
    }

    @Test
    void testCompleteTodo_SchimbaStatusul() {
        // Arrange
        TodoItem item = new TodoItem();
        item.setId(10L);
        item.setDescription("Exercitii");
        item.setCompleted(false);

        when(todoRepo.findById(10L)).thenReturn(Optional.of(item));

        // Act
        todoService.completeTodo(10L);

        // Assert
        assertTrue(item.isCompleted());
        assertTrue(item.getDescription().contains("✅"));
        verify(todoRepo).save(item);
    }
    @Test
    void testUpdateTodo_Succes() {
        // Arrange
        TodoItem item = new TodoItem();
        item.setId(5L);
        item.setDescription("Vechea descriere");

        when(todoRepo.findById(5L)).thenReturn(Optional.of(item));

        // Act
        todoService.updateTodo(5L, "Descriere noua");

        // Assert
        assertEquals("Descriere noua", item.getDescription());
        verify(todoRepo).save(item);
    }
}