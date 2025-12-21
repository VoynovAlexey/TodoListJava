package service;

import org.example.dto.*;
import org.example.entity.Status;
import org.example.entity.Task;
import org.example.exception.RequiredTaskParamsException;
import org.example.exception.UnableToFindTaskException;
import org.example.exception.WrongDateException;
import org.example.repository.TaskRepository;
import org.example.repository.TaskRepositoryImpl;
import org.example.service.TaskService;
import org.example.service.TaskServiceImpl;
import org.example.utils.FieldWrapper;
import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.Mock;
import org.mockito.Mockito;
import org.mockito.junit.jupiter.MockitoExtension;

import java.time.LocalDate;
import java.util.ArrayList;
import java.util.Comparator;
import java.util.List;
import java.util.function.Predicate;
import java.util.stream.Collectors;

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


    @Test
    void testSave() {
        Task task = new Task();
        task.setId(1L);
        task.setName("name");
        task.setDescription("description");
        task.setExpiryDate(LocalDate.now().plusDays(3));
        task.setStatus(Status.TODO);
        TaskDto taskDto = new TaskDto(task);

        CreateTaskDto createTaskDto = new CreateTaskDto("name", "description", LocalDate.now().plusDays(3));

        Mockito.when(taskRepository.save(any(Task.class))).thenReturn(taskDto);

        Assertions.assertEquals(taskDto, taskService.save(createTaskDto));
        Mockito.verify(taskRepository).save(any(Task.class));
    }

    @Test
    void testSaveNoName() {
        CreateTaskDto createTaskDto = new CreateTaskDto("", "description", LocalDate.now().plusDays(3));

        Assertions.assertThrows(RequiredTaskParamsException.class, () -> taskService.save(createTaskDto));
        Mockito.verify(taskRepository, Mockito.never()).save(any(Task.class));
    }

    @Test
    void testSaveBlankName() {
        CreateTaskDto createTaskDto = new CreateTaskDto("    ", "description", LocalDate.now().plusDays(3));

        Assertions.assertThrows(RequiredTaskParamsException.class, () -> taskService.save(createTaskDto));
        Mockito.verify(taskRepository, Mockito.never()).save(any(Task.class));
    }


    @Test
    void testSaveNoDescription() {
        CreateTaskDto createTaskDto = new CreateTaskDto("name", "", LocalDate.now().plusDays(3));

        Assertions.assertThrows(RequiredTaskParamsException.class, () -> taskService.save(createTaskDto));
        Mockito.verify(taskRepository, Mockito.never()).save(any(Task.class));
    }

    @Test
    void testSaveBlankDescription() {
        CreateTaskDto createTaskDto = new CreateTaskDto("name", "           ", LocalDate.now().plusDays(3));

        Assertions.assertThrows(RequiredTaskParamsException.class, () -> taskService.save(createTaskDto));
        Mockito.verify(taskRepository, Mockito.never()).save(any(Task.class));
    }

    @Test
    void testSaveOldDate() {
        CreateTaskDto createTaskDto = new CreateTaskDto("name", "description", LocalDate.now().minusDays(3));

        Assertions.assertThrows(WrongDateException.class, () -> taskService.save(createTaskDto));
        Mockito.verify(taskRepository, Mockito.never()).save(any(Task.class));
    }

    @Test
    void testUpdate() {
        Task task = new Task();
        task.setId(1L);
        task.setName("name");
        task.setDescription("description");
        task.setExpiryDate(LocalDate.now().plusDays(3));
        task.setStatus(Status.TODO);
        TaskDto taskDto = new TaskDto(task);

        Mockito.when(taskRepository.update(eq(1L), any(TaskDto.class))).thenReturn(taskDto);

        UpdateTaskDto updateTaskDto = new UpdateTaskDto(1L, FieldWrapper.of("name"), FieldWrapper.of("description"), FieldWrapper.of(LocalDate.now().plusDays(4)), FieldWrapper.of(Status.TODO));

        Assertions.assertEquals(taskDto,taskService.update(updateTaskDto));
        Mockito.verify(taskRepository).update(eq(1L), any(TaskDto.class));
        Mockito.verify(taskRepository).getById(1L);
    }

    @Test
    void testUpdateNulls() {
        Task task = new Task();
        task.setId(1L);
        task.setName("name");
        task.setDescription("description");
        task.setExpiryDate(LocalDate.now().plusDays(3));
        task.setStatus(Status.TODO);
        TaskDto taskDto = new TaskDto(task);

        Mockito.when(taskRepository.update(eq(1L), any(TaskDto.class))).thenReturn(taskDto);
        Mockito.when(taskRepository.getById(1L)).thenReturn(taskDto);

        UpdateTaskDto updateTaskDto = new UpdateTaskDto(1L, null, null, null, null);

        Assertions.assertEquals(taskDto,taskService.update(updateTaskDto));
        Mockito.verify(taskRepository).update(eq(1L), any(TaskDto.class));
        Mockito.verify(taskRepository).getById(1L);
    }

    @Test
    void testUpdateExpiryDateNull() {
        Task task = new Task();
        task.setId(1L);
        task.setName("name");
        task.setDescription("description");
        task.setExpiryDate(LocalDate.now().plusDays(3));
        task.setStatus(Status.TODO);
        TaskDto taskDto = new TaskDto(task);

        Mockito.when(taskRepository.update(eq(1L), any(TaskDto.class))).thenReturn(taskDto);

        UpdateTaskDto updateTaskDto = new UpdateTaskDto(1L, FieldWrapper.of("name"), FieldWrapper.of("description"), FieldWrapper.of(null), FieldWrapper.of(Status.TODO));

        Assertions.assertEquals(taskDto,taskService.update(updateTaskDto));
        Mockito.verify(taskRepository).update(eq(1L), any(TaskDto.class));
        Mockito.verify(taskRepository).getById(1L);
    }

    @Test
    void testUpdateNoId() {
        UpdateTaskDto updateTaskDto = new UpdateTaskDto(null, FieldWrapper.of("name"), FieldWrapper.of("description"), FieldWrapper.of(LocalDate.now().plusDays(4)), FieldWrapper.of(Status.TODO));
        Assertions.assertThrows(UnableToFindTaskException.class, () -> taskService.update(updateTaskDto));
        Mockito.verify(taskRepository, Mockito.never()).update(eq(1L), any(TaskDto.class));
    }

    @Test
    void testUpdateDateBeforeToday() {
        UpdateTaskDto updateTaskDto = new UpdateTaskDto(1L, FieldWrapper.of("name"), FieldWrapper.of("description"), FieldWrapper.of(LocalDate.now().minusDays(4)), FieldWrapper.of(Status.TODO));
        Assertions.assertThrows(WrongDateException.class, () -> taskService.update(updateTaskDto));
        Mockito.verify(taskRepository, Mockito.never()).update(eq(1L), any(TaskDto.class));
    }

    @Test
    void testDelete() {
        Task task = new Task();
        task.setId(1L);
        task.setName("name");
        task.setDescription("description");
        task.setExpiryDate(LocalDate.now().plusDays(3));
        task.setStatus(Status.TODO);
        TaskDto taskDto = new TaskDto(task);

        Mockito.when(taskRepository.deleteById(1L)).thenReturn(taskDto);
        Assertions.assertEquals(taskDto,taskService.deleteById(1L));
        Mockito.verify(taskRepository).deleteById(1L);
    }

    @Test
    void testFilterNoSort() {
        List<Task> taskList = getTaskList().stream()
                .sorted(Comparator.comparingLong(Task::getId))
                .filter(task -> task.getStatus() == Status.TODO)
                .collect(Collectors.toList());
        Mockito.when(taskRepository.getAll(
                any(Predicate.class),
                any(Comparator.class),
                eq(5),
                eq(0)
        )).thenReturn(taskList);

        FilterTaskDto filterTaskDto = new FilterTaskDto(Status.TODO, null);
        Page<TaskDto> taskDtoPage = taskService.filter(filterTaskDto, 0);
        Assertions.assertEquals(taskList, taskDtoPage.value());
        Assertions.assertEquals(0, taskDtoPage.pageNumber());
        Mockito.verify(taskRepository).count();
        Mockito.verify(taskRepository).getAll(
                any(Predicate.class),
                any(Comparator.class),
                eq(5),
                eq(0)
        );
    }

    @Test
    void testFilterSortNoStatus() {
        List<Task> taskList = getTaskList().stream()
                .sorted(Comparator.comparingLong(Task::getId))
                .collect(Collectors.toList());
        Mockito.when(taskRepository.getAll(
                any(Predicate.class),
                any(Comparator.class),
                eq(5),
                eq(0)
        )).thenReturn(taskList);

        FilterTaskDto filterTaskDto = new FilterTaskDto(Status.NO_STATUS, null);
        Page<TaskDto> taskDtoPage = taskService.filter(filterTaskDto, 0);
        Assertions.assertEquals(taskList, taskDtoPage.value());
        Assertions.assertEquals(0, taskDtoPage.pageNumber());
        Mockito.verify(taskRepository).count();
        Mockito.verify(taskRepository).getAll(
                any(Predicate.class),
                any(Comparator.class),
                eq(5),
                eq(0)
        );
    }

    @Test
    void testSortStatusAsc() {
        List<Task> taskList = getTaskList().stream()
                .sorted(Comparator.comparingInt(t -> t.getStatus().ordinal()))
                .collect(Collectors.toList());
        Mockito.when(taskRepository.getAll(
                any(Predicate.class),
                any(Comparator.class),
                eq(5),
                eq(0)
        )).thenReturn(taskList);


        SortTaskDto sortTaskDto = new SortTaskDto(FilterField.STATUS, FilterType.ASC);

        FilterTaskDto filterTaskDto = new FilterTaskDto(null, sortTaskDto);
        Page<TaskDto> taskDtoPage = taskService.filter(filterTaskDto, 0);
        Assertions.assertEquals(taskList, taskDtoPage.value());
        Assertions.assertEquals(0, taskDtoPage.pageNumber());
        Mockito.verify(taskRepository).count();
        Mockito.verify(taskRepository).getAll(
                any(Predicate.class),
                any(Comparator.class),
                eq(5),
                eq(0)
        );
    }

    @Test
    void testSortDateDesc() {
        List<Task> taskList = getTaskList().stream()
                .sorted(Comparator.comparing(Task::getExpiryDate).reversed())
                .collect(Collectors.toList());
        Mockito.when(taskRepository.getAll(
                any(Predicate.class),
                any(Comparator.class),
                eq(5),
                eq(0)
        )).thenReturn(taskList);


        SortTaskDto sortTaskDto = new SortTaskDto(FilterField.EXPIRY_DATE, FilterType.DESC);

        FilterTaskDto filterTaskDto = new FilterTaskDto(null, sortTaskDto);
        Page<TaskDto> taskDtoPage = taskService.filter(filterTaskDto, 0);
        Assertions.assertEquals(taskList, taskDtoPage.value());
        Assertions.assertEquals(0, taskDtoPage.pageNumber());
        Mockito.verify(taskRepository).count();
        Mockito.verify(taskRepository).getAll(
                any(Predicate.class),
                any(Comparator.class),
                eq(5),
                eq(0)
        );
    }

    @Test
    void testFilterNullSortNull() {
        List<Task> taskList = getTaskList().stream()
                .sorted(Comparator.comparingLong(Task::getId))
                .collect(Collectors.toList());
        Mockito.when(taskRepository.getAll(
                any(Predicate.class),
                any(Comparator.class),
                eq(5),
                eq(0)
        )).thenReturn(taskList);


        FilterTaskDto filterTaskDto = new FilterTaskDto(null, null);
        Page<TaskDto> taskDtoPage = taskService.filter(filterTaskDto, 0);
        Assertions.assertEquals(taskList, taskDtoPage.value());
        Assertions.assertEquals(0, taskDtoPage.pageNumber());
        Mockito.verify(taskRepository).count();
        Mockito.verify(taskRepository).getAll(
                any(Predicate.class),
                any(Comparator.class),
                eq(5),
                eq(0)
        );
    }

    @Test
    void testFilterMaxPageNumber() {
        Mockito.when(taskRepository.getAll(
                any(Predicate.class),
                any(Comparator.class),
                eq(5),
                eq(5)
        )).thenReturn(new ArrayList());
        Mockito.when(taskRepository.count()).thenReturn(10);
        FilterTaskDto filterTaskDto = new FilterTaskDto(null, null);
        Page<TaskDto> taskDtoPage = taskService.filter(filterTaskDto, 10);
        Assertions.assertEquals(1, taskDtoPage.pageNumber());
        Mockito.verify(taskRepository).count();
    }

    @Test
    void testFilterNegativePageNumber() {
        Mockito.when(taskRepository.getAll(
                any(Predicate.class),
                any(Comparator.class),
                eq(5),
                eq(0)
        )).thenReturn(new ArrayList());
        Mockito.when(taskRepository.count()).thenReturn(20);
        FilterTaskDto filterTaskDto = new FilterTaskDto(null, null);
        Page<TaskDto> taskDtoPage = taskService.filter(filterTaskDto, -3);
        Assertions.assertEquals(0, taskDtoPage.pageNumber());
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
