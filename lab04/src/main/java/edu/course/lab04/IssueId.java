package edu.course.lab04;

import java.util.Objects;

/**
 * Неизменяемый ключ задачи.
 * Логическое равенство: projectCode + number (оба поля участвуют и в equals, и в hashCode).
 */
public final class IssueId {
    private final String projectCode;
    private final int number;

    public IssueId(String projectCode, int number) {
        this.projectCode = Objects.requireNonNull(projectCode, "projectCode");
        this.number = number;
    }

    public String projectCode() {
        return projectCode;
    }

    public int number() {
        return number;
    }

    @Override
    public boolean equals(Object o) {
        if (this == o) return true;
        if (o == null || getClass() != o.getClass()) return false;
        IssueId other = (IssueId) o;
        return number == other.number && projectCode.equals(other.projectCode);
    }

    @Override
    public int hashCode() {
        return Objects.hash(projectCode, number);
    }

    @Override
    public String toString() {
        return projectCode + "-" + number;
    }
}
