package service;

import org.example.dto.Page;
import org.example.entity.Status;
import org.example.entity.Task;
import org.example.repository.TaskRepository;
import org.example.repository.TaskRepositoryImpl;
import org.example.service.TaskService;
import org.example.service.TaskServiceImpl;
import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.Mockito;
import org.mockito.junit.jupiter.MockitoExtension;

import java.time.LocalDate;
import java.util.Comparator;
import java.util.List;
import java.util.function.Predicate;

import static org.mockito.ArgumentMatchers.any;
import static org.mockito.ArgumentMatchers.eq;

/**
 * Тесты для {@link TaskServiceImpl}
 *
 * @author Alexey Voynov
 * @since 14.12.2025
 */
@ExtendWith(MockitoExtension.class)
public class TaskServiceImplTest {

    @Mock
    private TaskRepositoryImpl taskRepository;

    private TaskServiceImpl taskService;

    @BeforeEach
    void setUp() {
        taskService = new TaskServiceImpl(taskRepository, 5);
    }

    @Test
    void testGetAll() {
        int pageNumber = 0;
        Mockito.when(taskRepository.count()).thenReturn(12);
        Mockito.when(taskRepository.getAll(
                any(Predicate.class),
                any(Comparator.class),
                eq(5),
                eq(0)
                )).thenReturn(getTaskList());
        Assertions.assertEquals(new Page<>(pageNumber, getTaskList()), taskService.getAll(pageNumber));
        Mockito.verify(taskRepository).getAll(
                any(Predicate.class),
                any(Comparator.class),
                eq(5),
                eq(0));
        Mockito.verify(taskRepository).count();
    }

    private List<Task> getTaskList() {
        return List.of(
            new Task(1L, "Купить продукты", "Молоко, хлеб, яйца", LocalDate.now().plusDays(2), Status.TODO),
            new Task(2L, "Сделать ужин", "Сварить кашу", LocalDate.now().plusDays(5), Status.IN_PROGRESS),
            new Task(3L, "Поесть", "Съесть кашу", LocalDate.now().plusDays(1), Status.TODO),
            new Task(4L, "Почитать", "Прочитать статью", LocalDate.now(), Status.IN_PROGRESS),
            new Task(5L, "Закончить проект", "Доделать TODO", LocalDate.now().plusDays(3), Status.DONE)
        );
    }


}
