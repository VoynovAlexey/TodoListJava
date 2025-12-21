package org.example.view;

import org.example.dto.Page;
import org.example.dto.TaskDto;
import org.example.entity.Task;


/**
 * TODO Class Description
 *
 * @author Alexey Voynov
 * @since 13.12.2025
 */
public interface TaskView {
    void printWrongInput();

    void printCreated(TaskDto task);

    void printUpdate(TaskDto task);

    void printRemove(TaskDto task);

    void printList(Page<TaskDto> taskList);

    void printException(Exception e);

    void printHelp();

    void printCommand(String inputLine);
}
