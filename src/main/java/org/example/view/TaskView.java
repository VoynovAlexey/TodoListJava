package org.example.view;

import org.example.dto.Page;
import org.example.entity.Task;


/**
 * TODO Class Description
 *
 * @author Alexey Voynov
 * @since 13.12.2025
 */
public interface TaskView {
    void printWrongInput();

    void printCreated(Task task);

    void printUpdate(Task task);

    void printRemove(Task task);

    // ВЫВОДИМ СООБЩЕНИЕ ПОТОМ СПИСОК, ПОТОМУ ЧТО ТАМ МОЖЕТ БЫТЬ ТАКОЕ ЧТО СТРАНИЦА ПОСЛЕДНЯЯ ИЛИ ПЕРВАЯ И ВПЕРЕД-НАЗАД НЕ ПОЙТИ
    void printList(Page<Task> taskList);

    void printException(Exception e);

    void printHelp();

    void printCommand(String inputLine);
}
