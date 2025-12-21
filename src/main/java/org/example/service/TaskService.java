package org.example.service;

import org.example.dto.*;
import org.example.entity.Task;


/**
 * TODO Class Description
 *
 * @author Alexey Voynov
 * @since 12.12.2025
 */
public interface TaskService {

    TaskDto save(CreateTaskDto createTaskDto);

    TaskDto update(UpdateTaskDto updateTaskDto);

    Page<TaskDto> filter(FilterTaskDto filterTaskDto, int pageNumber);

    Page<TaskDto> getAll(int pageNumber);

    TaskDto deleteById(long id);
}
