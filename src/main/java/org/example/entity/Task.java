package org.example.entity;

import lombok.*;
import org.example.dto.CreateTaskDto;
import org.example.dto.TaskDto;
import org.example.dto.UpdateTaskDto;

import java.time.LocalDate;

/**
 * TODO Class Description
 *
 * @author Alexey Voynov
 * @since 12.12.2025
 */
@AllArgsConstructor
@NoArgsConstructor
@Getter
@Setter
@EqualsAndHashCode
@ToString
public class Task implements Cloneable {

    private Long id;
    private String name;
    private String description;
    private LocalDate expiryDate;
    private Status status;

    public Task(CreateTaskDto createTaskDto) {
        this.name = createTaskDto.name();
        this.description = createTaskDto.description();
        this.status = Status.TODO;
        this.expiryDate =
                createTaskDto.expiryDate() == null ? LocalDate.now().plusDays(7) : createTaskDto.expiryDate();
    }

    public Task(UpdateTaskDto updateTaskDto) {
        this.name = updateTaskDto.name().getValue();
        this.description = updateTaskDto.description().getValue();
        this.expiryDate = updateTaskDto.expiryDate().getValue();
        this.status = updateTaskDto.status().getValue();
        this.id = updateTaskDto.id();
    }

    public void update(TaskDto taskDto) {
        this.id = taskDto.id();
        this.name = taskDto.name();
        this.description = taskDto.description();
        this.expiryDate = taskDto.expiryDate();
        this.status = taskDto.status();
    }
}
