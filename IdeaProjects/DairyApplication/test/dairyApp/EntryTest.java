
package dairyApp;

import org.junit.jupiter.api.*;
import static org.junit.jupiter.api.Assertions.*;

class EntryTest {

    @Test
    void testEntryCreatedSuccessfully() {
        Entry entry = new Entry(1, "My Day", "Today was great");
        assertEquals(1, entry.getEntryId());
        assertEquals("My Day", entry.getTitleOfEntry());
        assertEquals("Today was great", entry.getBodyOfEntry());
    }

    @Test
    void testEntryThrowsExceptionWhenTitleIsNull() {
        assertThrows(IllegalArgumentException.class, () -> new Entry(1, null, "Body"));
    }

    @Test
    void testEntryThrowsExceptionWhenTitleIsBlank() {
        assertThrows(IllegalArgumentException.class, () -> new Entry(1, "   ", "Body"));
    }

    @Test
    void testEntryThrowsExceptionWhenBodyIsNull() {
        assertThrows(IllegalArgumentException.class, () -> new Entry(1, "Title", null));
    }

    @Test
    void testEntryThrowsExceptionWhenBodyIsBlank() {
        assertThrows(IllegalArgumentException.class, () -> new Entry(1, "Title", "  "));
    }

    @Test
    void testSetTitleUpdatesTitle() {
        Entry entry = new Entry(1, "MY FIRST DAY AT SEMICOLON", "Chaiii");
        assertEquals(entry.getTitleOfEntry(),"MY FIRST DAY AT SEMICOLON");
        entry.setTitleOfEntry("New Title");
        assertEquals("New Title", entry.getTitleOfEntry());
    }

    @Test
    void testSetBodyUpdatesBody() {
        Entry entry = new Entry(1, "Title", "O");
        entry.setBodyOfEntry("New Body");
        assertEquals("New Body", entry.getBodyOfEntry());
    }

    @Test
    void testSetTitleThrowsWhenNull() {
        Entry entry = new Entry(1, "Title", "Body");
        assertThrows(IllegalArgumentException.class, () -> entry.setTitleOfEntry(null));
    }

    @Test
    void testSetBodyThrowsWhenBlank() {
        Entry entry = new Entry(1, "Title", "Body");
        assertThrows(IllegalArgumentException.class, () -> entry.setBodyOfEntry(""));
    }

    @Test
    void testSetEntryId() {
        Entry entry = new Entry(1, "Title", "Body");
        entry.setEntryId(99);
        assertEquals(99, entry.getEntryId());
    }
}