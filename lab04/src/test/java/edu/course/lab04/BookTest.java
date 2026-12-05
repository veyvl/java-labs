package edu.course.lab04;

import static org.junit.jupiter.api.Assertions.*;

import java.util.HashMap;
import java.util.Map;
import org.junit.jupiter.api.Test;

class BookTest {
    @Test
    void valueIsFoundByAnotherInstanceWithSameIsbn() {
        Map<Book, String> map = new HashMap<>();
        map.put(new Book("978-5-1", "Java"), "shelf A");

        assertEquals("shelf A", map.get(new Book("978-5-1", "Другое название")));
    }

    @Test
    void booksWithDifferentIsbnAreNotEqual() {
        Book a = new Book("978-5-1", "Java");
        Book b = new Book("978-5-2", "Java");

        assertNotEquals(a, b);
    }
}
