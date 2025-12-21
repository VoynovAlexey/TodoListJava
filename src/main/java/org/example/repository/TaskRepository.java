package org.example.repository;

import org.example.dto.TaskDto;
import org.example.entity.Task;

import java.util.Comparator;
import java.util.List;
import java.util.function.Predicate;

/**
 * TODO Class Description
 *
 * @author Alexey Voynov
 * @since 12.12.2025
 */
public interface TaskRepository {

    TaskDto save(Task task);

    List<TaskDto> getAll(Predicate<Task> filter, Comparator<Task> sort, int limit, int offset);

    TaskDto getById(long id);

    TaskDto update(long id, TaskDto updateTaskDto);

    TaskDto deleteById(long id);

    int count();
}
