package dairyApp;

import dairyApp.Diaries;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;
class DiariesTest {

     Diaries diaries;

    @BeforeEach
    void setUp() {
        diaries = new Diaries();
    }

    @Test
    void testInitialDiaryCountIsZero() {
        assertEquals(0, diaries.getNumberOfDiaries());
    }

    @Test
    void testAddDiaryIncreasesCount() {
        assertEquals(0, diaries.getNumberOfDiaries());

        diaries.addDiary("Alice", "pass1");
        assertEquals(1, diaries.getNumberOfDiaries());
    }

    @Test
    void testAddMultipleDiaries() {
        diaries.addDiary("Alice", "pass1");
        diaries.addDiary("Bob", "pass2");
        diaries.addDiary("Carol", "pass3");
        assertEquals(3, diaries.getNumberOfDiaries());
    }


    @Test
    void testAddDiaryThrowsForDuplicateUsername() {
        diaries.addDiary("david", "pass1");
        assertThrows(IllegalArgumentException.class, () -> diaries.addDiary("david", "pass2"));
    }



    @Test
    void testFindByUsernameReturnsCorrectDiary() {
        diaries.addDiary("david", "pass1");
        Diary diary = diaries.findByUsername("david");
        assertNotNull(diary);
        assertEquals("david", diary.getUsername());
    }


    @Test
    void testFindByUsernameReturnsNullIfUserNameIsNotFound() {
        assertNull(diaries.findByUsername("samuel"));
    }


    @Test
    void testFindByUsernameThrowsExceptionWhenBlank() {
        assertThrows(IllegalArgumentException.class, () -> diaries.findByUsername("  "));
    }


    @Test
    void testDeleteDiaryReducesCount() {
        assertEquals(0, diaries.getNumberOfDiaries());
        diaries.addDiary("Davis", "2345");
        diaries.addDiary("Alice", "pass1");
        diaries.delete("Alice", "pass1");
        assertEquals(1, diaries.getNumberOfDiaries());
    }

    @Test
    void testDeleteDiaryThrowsForNonExistentUsername() {
        assertThrows(IllegalArgumentException.class, () -> diaries.delete("power", "pass"));
    }

    @Test
    void testDeleteDiaryThrowsForWrongPassword() {
        diaries.addDiary("Alice", "pass1");
        assertThrows(IllegalArgumentException.class, () -> diaries.delete("Alice", "wrongpass"));
    }

    @Test
    void testDeleteDiaryDoesNotAffectOtherDiaries() {
        diaries.addDiary("Alice", "pass1");
        diaries.addDiary("Bob", "pass2");
        diaries.delete("Alice", "pass1");
        assertEquals(1, diaries.getNumberOfDiaries());
        assertNotNull(diaries.findByUsername("Bob"));
    }


}