package repository;

import org.example.entity.Status;
import org.example.entity.Task;
import org.example.repository.TaskRepository;
import org.example.repository.TaskRepositoryImpl;
import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.Test;

import java.time.LocalDate;
import java.util.HashMap;
import java.util.Map;

/**
 * TODO Class Description
 *
 * @author Alexey Voynov
 * @since 12.12.2025
 */
public class TaskRepositoryImplTest {

    private TaskRepository taskRepository = new TaskRepositoryImpl();

    @Test
    void testUpdate() {
        Task task = new Task();
        task.setName("name");
        task.setDescription("description");
        task.setStatus(Status.TODO);
        task.setExpiryDate(LocalDate.now().plusDays(2));

        task = taskRepository.save(task);

        Task taskUpdate = new Task();
        taskUpdate.setStatus(Status.IN_PROGRESS);
        Task taskUpdated = taskRepository.update(task.getId(), taskUpdate);
        Assertions.assertEquals(1, taskUpdated.getId());
    }

}
