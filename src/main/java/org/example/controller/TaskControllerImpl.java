package org.example.controller;

import lombok.RequiredArgsConstructor;
import org.example.dto.*;
import org.example.entity.Status;
import org.example.exception.RequiredTaskParamsException;
import org.example.exception.WrongDateFormatException;
import org.example.service.TaskService;
import org.example.utils.EnumUtils;
import org.example.utils.FieldWrapper;

import java.time.LocalDate;
import java.time.format.DateTimeFormatter;
import java.time.format.DateTimeParseException;
import java.util.List;
import java.util.Map;
import java.util.Optional;
import java.util.stream.Collectors;

/**
 * TODO Class Description
 *
 * @author Alexey Voynov
 * @since 12.12.2025
 */
@RequiredArgsConstructor
public class TaskControllerImpl implements TaskController {

    private final TaskService taskService;
    private static final DateTimeFormatter formatter = DateTimeFormatter.ofPattern("dd.MM.yyyy");
    private static final String NAME = "n";
    private static final String DESCRIPTION = "d";
    private static final String EXPIRY_DATE = "e";
    private static final String STATUS = "s";
    private static final List<String> FIELD_LIST = List.of(NAME, DESCRIPTION, EXPIRY_DATE, STATUS);

    //  add name descr expirydate
    //  add name descr 14.12.2025
    @Override
    public TaskDto add(List<String> inputList) {
        CreateTaskDto taskDto =
                new CreateTaskDto(inputList.get(1), inputList.get(2), parseLocalDate(inputList.get(3)));
        return taskService.save(taskDto);
    }

//    edit id n=... d=... e=... s=...
    @Override
    public TaskDto update(List<String> inputList) {
        Long taskId = Long.parseLong(inputList.get(1));
        UpdateTaskDto.UpdateTaskDtoBuilder builder = UpdateTaskDto.builder().id(taskId);
        System.out.println(inputList);
        Map<String, String> configMap = inputList.stream()
                .skip(2)
                .map(s -> s.split("="))
                .filter(pair -> pair.length == 2)
                .collect(Collectors.toMap(
                        pair -> pair[0],
                        pair -> pair[1] // если введено n= d=...
                ));
        FIELD_LIST.stream().forEach(field -> {
            FieldWrapper<String> value = FieldWrapper.of(configMap.get(field));
            switch (field) {
                case NAME -> builder.name(value);
                case DESCRIPTION -> builder.description(value);
                case EXPIRY_DATE -> builder.expiryDate(parseLocalDateWrapper(value));
                case STATUS -> builder.status(getEnumValueWrapper(Status.class, value));
            }
        });
        return taskService.update(builder.build());
    }

//    remove id
    @Override
    public TaskDto remove(List<String> inputList) {
        return taskService.deleteById(Long.parseLong(inputList.get(1)));
    }

//    list
    @Override
    public Page<TaskDto> list(int currentPage) {
        return taskService.getAll(currentPage);
    }

//    filter TODO / IN_PROGRESS / DONE status ASC/DESC
//    filter TODO / IN_PROGRESS / DONE expiryDate ASC/DESC
    @Override
    public Page<TaskDto> filter(List<String> inputList, int currentPage) {
        FilterTaskDto.FilterTaskDtoBuilder builder = addSortingTaskDto(inputList, 2);
        Status status = EnumUtils.getValue(Status.class, inputList.get(1))
                .orElseThrow(() -> new RequiredTaskParamsException("filter way", inputList.get(1)));
        builder.status(status);
        return taskService.filter(builder.build(), currentPage);
    }

//    sort status ASC/DESC
//    sort expirydate ASC/DESC
    @Override
    public Page<TaskDto> sort(List<String> inputList, int currentPage) {
        return taskService.filter(addSortingTaskDto(inputList, 1).build(), currentPage);
    }

    private FilterTaskDto.FilterTaskDtoBuilder addSortingTaskDto(
            List<String> inputList,
            int filterFieldIndex
    ) {
        FilterTaskDto.FilterTaskDtoBuilder builder = FilterTaskDto.builder();
        if (inputList.size() > filterFieldIndex) {
            FilterField field = getEnumValue(FilterField.class, inputList.get(filterFieldIndex));
            FilterType way = getEnumValue(FilterType.class, inputList.get(filterFieldIndex + 1));
            builder.sortTaskDto(new SortTaskDto(field, way));
        }
        return builder;
    }

    private <E extends Enum<E>> E getEnumValue(Class<E> enumClass, String value) {
        if (value == null) {
            return null;
        }
        return EnumUtils
                .getValue(enumClass, value)
                .orElseThrow(() -> new RequiredTaskParamsException("filter way", value));
    }

    private <E extends Enum<E>> FieldWrapper<E> getEnumValueWrapper(Class<E> enumClass, FieldWrapper<String> value) {
        return FieldWrapper.of(getEnumValue(enumClass, value.getValue()));
    }

    private LocalDate parseLocalDate(String localDateString) {
        if (localDateString == null) {
            return null;
        }
        try {
            return LocalDate.parse(localDateString, formatter);
        } catch (DateTimeParseException e) {
            throw new WrongDateFormatException(localDateString);
        }
    }


    private FieldWrapper<LocalDate> parseLocalDateWrapper(FieldWrapper<String> localDateString) {
        return FieldWrapper.of(parseLocalDate(localDateString.getValue()));
    }


    /*
    команды:
    add name descr expirydate
    edit task id n=... d=... e=... s=...
    remove id
    list
    filter TODO / IN_PROGRESS / DONE
    sort status ASC/DESC
    sort expirydate ASC/DESC
     */

}
