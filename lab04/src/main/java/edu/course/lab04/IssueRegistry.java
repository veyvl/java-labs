package edu.course.lab04;

import java.util.HashMap;
import java.util.Map;

/** Реестр задач: композиция с HashMap (наследования от HashMap нет). */
public class IssueRegistry {
    private final Map<IssueId, ProjectTask> tasks = new HashMap<>();

    /** Добавляет или заменяет значение; возвращает прежнее значение либо null. */
    public ProjectTask put(IssueId id, ProjectTask task) {
        return tasks.put(id, task);
    }

    public ProjectTask get(IssueId id) {
        return tasks.get(id);
    }

    /** Удаляет значение; возвращает удалённое значение либо null. */
    public ProjectTask remove(IssueId id) {
        return tasks.remove(id);
    }

    public boolean containsKey(IssueId id) {
        return tasks.containsKey(id);
    }

    public int size() {
        return tasks.size();
    }
}
