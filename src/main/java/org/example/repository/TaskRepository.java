package org.example.repository;

import org.example.dto.Page;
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

    Task save(Task task);

    List<Task> getAll(Predicate<Task> filter, Comparator<Task> sort, int limit, int offset);

    Task getById(long id);

    Task update(long id, Task task);

    Task deleteById(long id);

    int count();
}
