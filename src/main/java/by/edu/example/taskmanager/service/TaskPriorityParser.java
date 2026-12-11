package by.edu.example.taskmanager.service;

import by.edu.example.taskmanager.exception.InvalidTaskPriorityException;
import by.edu.example.taskmanager.model.TaskPriority;
import org.springframework.stereotype.Component;

import java.util.Locale;

/** Разбирает текстовое значение приоритета без учёта регистра. */
@Component
public class TaskPriorityParser {

    /**
     * Преобразует строку в приоритет задачи.
     *
     * @param rawValue значение параметра запроса, может быть null
     * @return приоритет или null, если параметр не передан
     * @throws InvalidTaskPriorityException если значение неизвестно
     */
    public TaskPriority parse(String rawValue) {
        if (rawValue == null) {
            return null;
        }
        try {
            return TaskPriority.valueOf(rawValue.trim().toUpperCase(Locale.ROOT));
        } catch (IllegalArgumentException cause) {
            throw new InvalidTaskPriorityException(rawValue, cause);
        }
    }
}
