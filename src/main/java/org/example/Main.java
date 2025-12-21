package org.example;

import org.example.config.AppConfig;
import org.example.controller.ControllerDispatcher;
import org.example.controller.ControllerDispatcherImpl;
import org.example.controller.TaskController;
import org.example.controller.TaskControllerImpl;
import org.example.repository.TaskRepository;
import org.example.repository.TaskRepositoryImpl;
import org.example.service.TaskService;
import org.example.service.TaskServiceImpl;
import org.example.view.TaskView;
import org.example.view.TaskViewImpl;

import java.io.*;

/**
 * TODO Class Description
 *
 * @author Alexey Voynov
 * @since 12.12.2025
 */
public class Main {
    public static void main(String[] args) {
        try {

            // Консоль -> консоль + файл
//            InputStream input = System.in;
//            PrintStream output = new PrintStream(new TeeOutputStream(
//                    System.out,
//                    new FileOutputStream("output.txt")
//            ));
//            boolean echoCommands = false;

            // Файл -> консоль + файл
            InputStream input = new FileInputStream("commands.txt");
            PrintStream output = new PrintStream(new TeeOutputStream(
                    System.out,
                    new FileOutputStream("output.txt")
            ));
            boolean echoCommands = true;

            AppConfig appConfig = new AppConfig();

            TaskRepository taskRepository = new TaskRepositoryImpl();
            TaskService taskService = new TaskServiceImpl(taskRepository, appConfig.getpageSize());
            TaskController taskController = new TaskControllerImpl(taskService);
            TaskView taskView = new TaskViewImpl(output);
            ControllerDispatcher dispatcher = new ControllerDispatcherImpl(
                    taskController, taskView, input, echoCommands
            );

            dispatcher.run();

        } catch (FileNotFoundException e) {
            System.err.println("File not found: " + e.getMessage());
        }
    }
}