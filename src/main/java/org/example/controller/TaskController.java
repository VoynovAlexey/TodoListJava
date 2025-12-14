package org.example.controller;

import org.example.dto.Page;
import org.example.entity.Task;

import java.util.List;

/**
 * TODO Class Description
 *
 * @author Alexey Voynov
 * @since 12.12.2025
 */
public interface TaskController {
    Task add(List<String> inputList);

    Task update(List<String> inputList);

    Task remove(List<String> inputList);

    Page<Task> list(List<String> inputList, int currentPage);

    Page<Task> filter(List<String> inputList, int currentPage);

    Page<Task> sort(List<String> inputList, int currentPage);
}
