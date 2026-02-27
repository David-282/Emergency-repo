package dairyApp;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

public class DiaryTest {

    Diary diary;

    @BeforeEach
    public void setUp() {
        diary = new Diary("David", "integer");
    }

    @Test
    public void testThatDiaryIsLockedUponCreation() {
        assertTrue(diary.isLocked());
    }

    @Test
    public void testThatDiaryCanBeUnlocked() {
        assertTrue(diary.isLocked());

        diary.unlockDiary("integer");
        assertFalse(diary.isLocked());
    }

    @Test
    public void testThatDiaryCanBeLockedAfterBeingUnlocked() {
        assertTrue(diary.isLocked());

        diary.unlockDiary("integer");
        diary.lockDairy();

        assertTrue(diary.isLocked());
    }

    @Test
    public void testThatCreatingDiaryWithEmptyNameThrowsException() {
        assertThrows(IllegalArgumentException.class,
                () -> new Diary("   ", "integer"));
    }

    @Test
    public void testDiaryThrowsExceptionWhenPasswordIsBlank() {
        assertThrows(IllegalArgumentException.class, () -> new Diary("Bob", "  "));
    }



    @Test
    void testUnlockThrowsOnWrongPassword() {
        assertThrows(IllegalArgumentException.class, () -> diary.unlockDiary("yutr"));

    }

    @Test
    void testThatEntryCanBeCreatedWhenUnlocked() {
        diary.unlockDiary("integer");
        diary.createEntry("Title", "Body");
        assertEquals(1, diary.numberOfEntries());
    }


    @Test
    void testCreatingMultipleEntriesIncreasesTheList() {
        diary.unlockDiary("integer");
        diary.createEntry("Entry 1", "Body 1");
        diary.createEntry("Entry 2", "Body 2");
        diary.createEntry("Entry 3", "Body 3");
        assertEquals(3, diary.numberOfEntries());
    }

    @Test
    void testFindByIdReturnsCorrectEntry() {
        diary.unlockDiary("integer");
        diary.createEntry("New Entry", "Hello world");
        diary.createEntry("Another Day","We go Again");
        Entry entry = diary.findById(2);
        assertNotNull(entry);
        assertEquals("Another Day", entry.getTitleOfEntry());
    }


    @Test
    void testFindByIdReturnsNullForNonExistentId() {
        diary.unlockDiary("integer");
        assertNull(diary.findById(99));
    }

    @Test
    void testDeleteEntryReducesCount() {
        diary.unlockDiary("integer");
        diary.createEntry("Entry 1", "Body 1");
        diary.createEntry("Entry 2", "Body 2");
        diary.deleteEntry(1);
        assertEquals(1, diary.numberOfEntries());
    }

    @Test
    void testDeleteEntryThrowsWhenLocked() {
        assertThrows(IllegalStateException.class, () -> diary.deleteEntry(1));
    }


    @Test
    void testDeleteEntryThrowsForNonExistentId() {
        diary.unlockDiary("integer");
        assertThrows(IllegalArgumentException.class, () -> diary.deleteEntry(99));
    }

    @Test
    void testViewEntryThrowsWhenLocked() {
        assertThrows(IllegalStateException.class, () -> diary.viewEntry(1));
    }


    }