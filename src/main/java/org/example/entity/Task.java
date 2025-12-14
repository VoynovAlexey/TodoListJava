package org.example.entity;

import lombok.*;
import org.example.dto.CreateTaskDto;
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

    public Task(Task other) {
        this(other.getId(), other.getName(), other.getDescription(), other.getExpiryDate(), other.getStatus());
    }

    public Task(CreateTaskDto createTaskDto) {
        this.name = createTaskDto.name();
        this.description = createTaskDto.description();
        this.status = Status.TODO;
        this.expiryDate =
                createTaskDto.expiryDate() == null ? LocalDate.now().plusDays(7) : createTaskDto.expiryDate();
    }

    public Task(UpdateTaskDto updateTaskDto) {
        this.name = updateTaskDto.name();
        this.description = updateTaskDto.description();
        this.expiryDate = updateTaskDto.expiryDate();
        this.status = updateTaskDto.status();
        this.id = updateTaskDto.id();
    }

    public Task clone()  {
        return new Task(this);
    }
}
