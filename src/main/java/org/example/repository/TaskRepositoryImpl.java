package org.example.repository;

import org.example.entity.Task;
import org.example.exception.NoSuchTaskException;

import java.util.Comparator;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.function.Predicate;

/**
 * TODO Class Description
 *
 * @author Alexey Voynov
 * @since 12.12.2025
 */
public class TaskRepositoryImpl implements TaskRepository {

    private Map<Long, Task> taskMap = new HashMap<>();
    private long nextId = 1L;

    /**
     * Копируем чтобы случайно не поменять объект в хранилище
     */
    @Override
    public Task save(Task task) {
        long id = nextId++;
        task.setId(id);
        taskMap.put(id, task);
        return task.clone();
    }

    @Override
    public Task getById(long id) {
        checkTaskExists(id);
        return taskMap.get(id);
    }

    @Override
    public List<Task> getAll(Predicate<Task> filter, Comparator<Task> sort, int limit, int offset) {
        return taskMap.values()
                .stream()
                .filter(filter::test)
                .sorted(sort::compare)
                .skip(offset)
                .limit(limit)
                .toList();
    }

    @Override
    public Task update(long id, Task task) {
        checkTaskExists(id);
        Task taskBeforeUpdate = getById(id);

        if (task.getName() != null) {
            taskBeforeUpdate.setName(task.getName());
        }
        if (task.getDescription() != null) {
            taskBeforeUpdate.setDescription(task.getDescription());
        }
        if (task.getExpiryDate() != null) {
            taskBeforeUpdate.setExpiryDate(task.getExpiryDate());
        }
        if (task.getStatus() != null) {
            taskBeforeUpdate.setStatus(task.getStatus());
        }
        return taskBeforeUpdate.clone();
    }

    @Override
    public Task deleteById(long id) {
        checkTaskExists(id);
        return taskMap.remove(id);
    }

    @Override
    public int count() {
        return taskMap.size();
    }

    private void checkTaskExists(Long id) {
        if (!taskMap.containsKey(id)) {
            throw new NoSuchTaskException(id);
        }
    }
}
