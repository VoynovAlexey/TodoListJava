package org.example.service;

import lombok.RequiredArgsConstructor;
import org.example.dto.*;
import org.example.entity.Status;
import org.example.entity.Task;
import org.example.exception.RequiredTaskParamsException;
import org.example.exception.UnableToFindTaskException;
import org.example.exception.WrongDateException;
import org.example.repository.TaskRepository;


import java.time.LocalDate;
import java.util.Comparator;
import java.util.List;
import java.util.function.Predicate;

/**
 * TODO Class Description
 *
 * @author Alexey Voynov
 * @since 12.12.2025
 */
@RequiredArgsConstructor
public class TaskServiceImpl implements TaskService {

    private final TaskRepository taskRepository;
    private final int pageSize;

    public TaskDto save(CreateTaskDto createTaskDto) {
        if (createTaskDto.name().isEmpty() || createTaskDto.name().isBlank()) {
            throw new RequiredTaskParamsException("name");
        }
        if (createTaskDto.description().isEmpty() || createTaskDto.description().isBlank()) {
            throw new RequiredTaskParamsException("description");
        }
        if (createTaskDto.expiryDate().isBefore(LocalDate.now())) {
            throw new WrongDateException(createTaskDto.expiryDate());
        }
        Task task = new Task(createTaskDto);
        return taskRepository.save(task);
    }

    public TaskDto update(UpdateTaskDto updateTaskDto) {
        if (updateTaskDto.id() == null) {
            throw new UnableToFindTaskException();
        }
        if (updateTaskDto.expiryDate() != null &&
                updateTaskDto.expiryDate().getValue() != null &&
                updateTaskDto.expiryDate().getValue().isBefore(LocalDate.now())
        ) {
            throw new WrongDateException(updateTaskDto.expiryDate().getValue());
        }
        TaskDto taskDto = taskRepository.getById(updateTaskDto.id());

        TaskDto.TaskDtoBuilder updatedTask = TaskDto.builder();

        updatedTask.name(updateTaskDto.name() == null ? taskDto.name() : updateTaskDto.name().getValue());
        updatedTask.description(updateTaskDto.description() == null ? taskDto.description() : updateTaskDto.description().getValue());
        updatedTask.expiryDate(updateTaskDto.expiryDate() == null ? taskDto.expiryDate() : updateTaskDto.expiryDate().getValue());
        updatedTask.status(updateTaskDto.status() == null ? taskDto.status() : updateTaskDto.status().getValue());
        return taskRepository.update(updateTaskDto.id(), updatedTask.build());
    }

    public Page<TaskDto> filter(FilterTaskDto filterTaskDto, int pageNumber) {
        Comparator<Task> comparator = Comparator.comparing((Task t) -> t.getId() == null ? 0L : t.getId());
        Predicate<Task> filterPredicate = x -> true;
        // филтруем по статусу
        if (filterTaskDto.status() != null && filterTaskDto.status() != Status.NO_STATUS) {
            filterPredicate = x -> x.getStatus() == filterTaskDto.status();
        }
        // сортируем
        if (filterTaskDto.sortTaskDto() != null) {
            SortTaskDto sortTaskDto = filterTaskDto.sortTaskDto();
            // по статусу
            if (sortTaskDto.filterField() == FilterField.STATUS) {
                comparator = Comparator.nullsLast(Comparator.comparing(Task::getStatus));
                // или по дате завершения
            } else if(sortTaskDto.filterField() == FilterField.EXPIRY_DATE) {
                comparator = Comparator.nullsLast(Comparator.comparing(Task::getExpiryDate));
            }
            // если надо фильтрацию в обратном порядке
            if (sortTaskDto.filterType() == FilterType.DESC) {
                comparator = comparator.reversed();
            }
        }
        // считаем номер страницы
        int tasksCount = taskRepository.count();
        int totalPageCount = (tasksCount + pageSize - 1) / pageSize;
        if (pageNumber < 0) {
            pageNumber = 0;
        } else if (pageNumber > totalPageCount) {
            pageNumber = totalPageCount - 1;
        }
        List<TaskDto> tasks =
                taskRepository.getAll(filterPredicate, comparator, pageSize, pageSize * pageNumber);
        return new Page<>(pageNumber, tasks);
    }

    public Page<TaskDto> getAll(int pageNumber) {
        return filter(new FilterTaskDto(Status.NO_STATUS, null), pageNumber);
    }

    public TaskDto deleteById(long id) {
        return taskRepository.deleteById(id);
    }
}
