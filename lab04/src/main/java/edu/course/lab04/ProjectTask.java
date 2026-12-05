package edu.course.lab04;

import java.util.Objects;

/** Минимальная версия задачи проекта (значение в реестре). */
public final class ProjectTask {
    private final String title;
    private final String assignee;

    public ProjectTask(String title, String assignee) {
        this.title = Objects.requireNonNull(title, "title");
        this.assignee = Objects.requireNonNull(assignee, "assignee");
    }

    public String title() {
        return title;
    }

    public String assignee() {
        return assignee;
    }

    @Override
    public boolean equals(Object o) {
        if (this == o) return true;
        if (o == null || getClass() != o.getClass()) return false;
        ProjectTask other = (ProjectTask) o;
        return title.equals(other.title) && assignee.equals(other.assignee);
    }

    @Override
    public int hashCode() {
        return Objects.hash(title, assignee);
    }

    @Override
    public String toString() {
        return "ProjectTask{title=" + title + ", assignee=" + assignee + "}";
    }
}
