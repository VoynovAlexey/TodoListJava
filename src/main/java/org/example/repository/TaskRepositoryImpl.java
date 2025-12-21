package org.example.repository;

import org.example.dto.TaskDto;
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
    public TaskDto save(Task task) {
        long id = nextId++;
        task.setId(id);
        taskMap.put(id, task);
        return new TaskDto(task);
    }

    @Override
    public TaskDto getById(long id) {
        return new TaskDto(getTaskById(id));
    }

    @Override
    public List<TaskDto> getAll(Predicate<Task> filter, Comparator<Task> sort, int limit, int offset) {
        return taskMap.values()
                .stream()
                .filter(t -> t.getStatus() != null && t.getExpiryDate() == null)
                .filter(filter::test)
                .sorted(sort::compare)
                .skip(offset)
                .limit(limit)
                .map(TaskDto::new)
                .toList();
    }

    @Override
    public TaskDto update(long id, TaskDto updateTaskDto) {
        checkTaskExists(id);
        Task task = getTaskById(id);
        task.update(updateTaskDto);
        return updateTaskDto;
    }

    @Override
    public TaskDto deleteById(long id) {
        checkTaskExists(id);
        return new TaskDto(taskMap.remove(id));
    }

    @Override
    public int count() {
        return taskMap.size();
    }

    private Task getTaskById(long id ) {
        checkTaskExists(id);
        return taskMap.get(id);
    }

    private void checkTaskExists(Long id) {
        if (!taskMap.containsKey(id)) {
            throw new NoSuchTaskException(id);
        }
    }
}
