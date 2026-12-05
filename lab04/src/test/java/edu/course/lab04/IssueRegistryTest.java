package edu.course.lab04;

import static org.junit.jupiter.api.Assertions.*;

import java.util.HashMap;
import java.util.Map;
import org.junit.jupiter.api.Test;

class IssueRegistryTest {

    /** Ключ с намеренно одинаковым hashCode у неравных экземпляров. */
    private static final class CollidingKey {
        private final String name;

        CollidingKey(String name) {
            this.name = name;
        }

        @Override
        public boolean equals(Object o) {
            return o instanceof CollidingKey other && name.equals(other.name);
        }

        @Override
        public int hashCode() {
            return 42;
        }
    }

    /** Изменяемый учебный ключ — только для эксперимента. */
    private static final class MutableKey {
        String name;

        MutableKey(String name) {
            this.name = name;
        }

        @Override
        public boolean equals(Object o) {
            return o instanceof MutableKey other && name.equals(other.name);
        }

        @Override
        public int hashCode() {
            return name.hashCode();
        }
    }

    private final ProjectTask task1 = new ProjectTask("Fix bug", "alice");
    private final ProjectTask task2 = new ProjectTask("Add feature", "bob");

    @Test
    void equalKeysFindSameValue() {
        IssueRegistry registry = new IssueRegistry();
        registry.put(new IssueId("LAB", 1), task1);

        IssueId another = new IssueId("LAB", 1);
        assertEquals(task1, registry.get(another));
        assertTrue(registry.containsKey(another));
    }

    @Test
    void putWithEqualKeyReplacesValueAndKeepsSize() {
        IssueRegistry registry = new IssueRegistry();
        registry.put(new IssueId("LAB", 1), task1);
        ProjectTask old = registry.put(new IssueId("LAB", 1), task2);

        assertEquals(task1, old);
        assertEquals(1, registry.size());
        assertEquals(task2, registry.get(new IssueId("LAB", 1)));
    }

    @Test
    void getMissingReturnsNull() {
        assertNull(new IssueRegistry().get(new IssueId("LAB", 99)));
    }

    @Test
    void removeDeletesValue() {
        IssueRegistry registry = new IssueRegistry();
        registry.put(new IssueId("LAB", 1), task1);

        assertEquals(task1, registry.remove(new IssueId("LAB", 1)));
        assertFalse(registry.containsKey(new IssueId("LAB", 1)));
        assertEquals(0, registry.size());
        assertNull(registry.remove(new IssueId("LAB", 1)));
    }

    @Test
    void differentKeysAreDifferentEntries() {
        IssueRegistry registry = new IssueRegistry();
        registry.put(new IssueId("LAB", 1), task1);
        registry.put(new IssueId("LAB", 2), task2);
        registry.put(new IssueId("DOC", 1), task2);

        assertEquals(3, registry.size());
    }

    @Test
    void equalsReturnsFalseForNullAndOtherType() {
        IssueId id = new IssueId("LAB", 1);

        assertFalse(id.equals(null));
        assertFalse(id.equals("LAB-1"));
    }

    @Test
    void equalsAndHashCodeAreConsistent() {
        IssueId a = new IssueId("LAB", 1);
        IssueId b = new IssueId("LAB", 1);

        assertEquals(a, b);
        assertEquals(a.hashCode(), b.hashCode());
        assertNotEquals(a, new IssueId("LAB", 2));
        assertNotEquals(a, new IssueId("DOC", 1));
    }

    @Test
    void collidingNonEqualKeysKeepDifferentValues() {
        CollidingKey a = new CollidingKey("a");
        CollidingKey b = new CollidingKey("b");
        assertEquals(a.hashCode(), b.hashCode());
        assertNotEquals(a, b);

        Map<CollidingKey, ProjectTask> map = new HashMap<>();
        map.put(a, task1);
        map.put(b, task2);

        assertEquals(2, map.size());
        assertEquals(task1, map.get(a));
        assertEquals(task2, map.get(b));
    }

    @Test
    void mutatingKeyAfterInsertBreaksLookup() {
        Map<MutableKey, ProjectTask> map = new HashMap<>();
        MutableKey key = new MutableKey("before");
        map.put(key, task1);
        assertEquals(task1, map.get(key));

        key.name = "after"; // hashCode изменился, запись лежит в старой корзине

        assertNull(map.get(key));
        assertFalse(map.containsKey(key));
        assertNull(map.get(new MutableKey("before"))); // корзина та же, но equals уже не совпадает
        assertEquals(1, map.size()); // запись «потеряна», но остаётся в карте
    }
}
