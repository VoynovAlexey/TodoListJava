package org.example.view;

import org.example.dto.Page;
import org.example.entity.Task;
import org.example.exception.TaskException;

import java.io.PrintStream;
import java.time.format.DateTimeFormatter;
import java.util.Arrays;

/**
 * TODO Class Description
 *
 * @author Alexey Voynov
 * @since 13.12.2025
 */
public class TaskViewImpl implements TaskView {

    private final PrintStream out;  // Добавлено

    public TaskViewImpl() {
        this(System.out);
    }

    public TaskViewImpl(PrintStream out) {  // Добавлено
        this.out = out;
    }

    @Override
    public void printCreated(Task task) {
        out.println("Create task: " + task);
    }

    @Override
    public void printUpdate(Task task) {
        out.println("Update task: " + task);
    }

    @Override
    public void printRemove(Task task) {
        out.println("Remove task:" + task);
    }

    @Override
    public void printList(Page<Task> taskPage) {
        DateTimeFormatter formatter = DateTimeFormatter.ofPattern("dd.MM.yyyy");
        String headerFormat = "%-5s %-20s %-30s %-15s %-15s%n";
        String rowFormat = "%-5d %-20s %-30s %-15s %-15s%n";
        out.format(headerFormat, "ID", "Name", "Description", "Expiry Date", "Status");
        out.println("-".repeat(90));

        for (Task task : taskPage.value()) {
            out.format(rowFormat,
                    task.getId(),
                    truncate(task.getName(), 20),
                    truncate(task.getDescription(), 30),
                    task.getExpiryDate().format(formatter),
                    task.getStatus()
            );
        }
    }

    @Override
    public void printException(Exception e) {
        if (e instanceof TaskException) {
            out.println(e.getClass().getSimpleName() + ": " + e.getMessage());
        } else {
            out.println(e.getClass().getSimpleName() + ": " + e.getMessage());
            out.println(Arrays.toString( e.getStackTrace()));
        }
    }

    @Override
    public void printHelp() {
        out.println("""
                    add name descr expirydate
                    edit task id n=... d=... e=... s=...
                    remove id
                    list
                    filter TODO/IN_PROGRESS/DONE
                    sort status ASC/DESC
                    sort expirydate ASC/DESC
                
                """);
    }

    @Override
    public void printCommand(String inputLine) {
        out.println("> " + inputLine);
    }

    @Override
    public void printWrongInput() {
        out.println("Wrong input");
    }

    private String truncate(String str, int maxLength) {
        if (str == null) return "";
        return str.length() > maxLength ? str.substring(0, maxLength - 3) + "..." : str;
    }
}
