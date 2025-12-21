package org.example.controller;

import org.example.dto.Page;
import org.example.dto.TaskDto;

import java.util.List;

/**
 * TODO Class Description
 *
 * @author Alexey Voynov
 * @since 12.12.2025
 */
public interface TaskController {
    TaskDto add(List<String> inputList);

    TaskDto update(List<String> inputList);

    TaskDto remove(List<String> inputList);

    Page<TaskDto> list(int currentPage);

    Page<TaskDto> filter(List<String> inputList, int currentPage);

    Page<TaskDto> sort(List<String> inputList, int currentPage);
}
