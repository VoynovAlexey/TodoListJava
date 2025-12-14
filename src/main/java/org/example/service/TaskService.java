package org.example.service;

import org.example.dto.CreateTaskDto;
import org.example.dto.FilterTaskDto;
import org.example.dto.Page;
import org.example.dto.UpdateTaskDto;
import org.example.entity.Task;


/**
 * TODO Class Description
 *
 * @author Alexey Voynov
 * @since 12.12.2025
 */
public interface TaskService {

    Task save(CreateTaskDto createTaskDto);

    Task update(UpdateTaskDto updateTaskDto);

    Page<Task> filter(FilterTaskDto filterTaskDto, int pageNumber);

    Page<Task> getAll(int pageNumber);

    Task deleteById(long id);
}
