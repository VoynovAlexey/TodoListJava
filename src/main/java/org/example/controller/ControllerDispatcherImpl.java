package org.example.controller;

import lombok.RequiredArgsConstructor;
import org.example.dto.Page;
import org.example.entity.Task;
import org.example.view.TaskView;

import java.io.InputStream;
import java.util.List;
import java.util.Scanner;

/**
 * TODO Class Description
 *
 * @author Alexey Voynov
 * @since 13.12.2025
 */
@RequiredArgsConstructor
public class ControllerDispatcherImpl implements ControllerDispatcher {

    private final TaskController controller;
    private final TaskView view;
    private int currentPage;
    private List<String> lastInput;
    private final InputStream input;
    private final boolean echoCommands;

    @Override
    public void run() {
        Scanner scanner = new Scanner(input);

        while (true) {
            String inputLine = scanner.nextLine().trim();
            if (inputLine.isEmpty() || inputLine.charAt(0) == '#') {
                continue;
            }
            if (echoCommands) {
                view.printCommand(inputLine);
            }
            List<String> inputArray;
//            if (inputLine.contains("\"")) {
//                inputArray = Arrays.stream(inputLine.split("\""))
//                        .map(String::trim)
//                        .filter(str -> !str.isBlank())
//                        .toList();
//            } else {
//                inputArray = List.of(inputLine.split("\\s++"));
//            }

            inputArray = List.of(inputLine.split("\\s++"));
            try {
                evaluateInput(inputArray);
            } catch (Exception e) {
                view.printException(e);
            }
        }
    }

    private void evaluateInput(List<String> inputList) {
        if (inputList.isEmpty()) {
            return;
        }
        switch (inputList.getFirst()) {
            case "add":
                view.printCreated(controller.add(inputList));
                break;
            case "edit":
                view.printUpdate(controller.update(inputList));
                break;
            case "remove":
                view.printRemove(controller.remove(inputList));
                break;
            case "list":
                evaluateList(controller.list(inputList, currentPage));
                break;
            case "filter":
                evaluateList(controller.filter(inputList, currentPage));
                break;
            case "sort":
                evaluateList(controller.sort(inputList, currentPage));
                break;
            case "next":
                currentPage++;
                evaluateInput(lastInput);
                break;
            case "prev":
                currentPage--;
                evaluateInput(lastInput);
                break;
            case "exit":
                System.exit(0);
                break;
            case "help":
                view.printHelp();
                break;
            default:
                view.printWrongInput();
        }
        if (!"next".equals(inputList.getFirst()) && !"prev".equals(inputList.getFirst())) {
            lastInput = inputList;
        }
    }

    private void evaluateList(Page<Task> taskPage) {
        currentPage = taskPage.pageNumber();
        view.printList(taskPage);
    }
}
