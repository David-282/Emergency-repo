import unittest
from src.diary_app.diary import Diary


class DiaryTest(unittest.TestCase):

    def setUp(self):
        self.diary = Diary("David", "integer")

    def test_that_diary_is_locked_upon_creation(self):
        self.assertTrue(self.diary.is_locked())

    def test_that_diary_can_be_unlocked(self):
        self.assertTrue(self.diary.is_locked())
        self.diary.unlock_diary("integer")
        self.assertFalse(self.diary.is_locked())

    def test_that_diary_can_be_locked_after_being_unlocked(self):
        self.assertTrue(self.diary.is_locked())
        self.diary.unlock_diary("integer")
        self.diary.lock_diary()
        self.assertTrue(self.diary.is_locked())

    def test_that_creating_diary_with_empty_name_raises_exception(self):
        with self.assertRaises(ValueError):
            Diary("   ", "integer")

    def test_diary_raises_exception_when_password_is_blank(self):
        with self.assertRaises(ValueError):
            Diary("Bob", "  ")

    def test_unlock_raises_on_wrong_password(self):
        with self.assertRaises(ValueError):
            self.diary.unlock_diary("yutr")

    def test_that_entry_can_be_created_when_unlocked(self):
        self.diary.unlock_diary("integer")
        self.diary.create_entry("Title", "Body")
        self.assertEqual(1, self.diary.number_of_entries())

    def test_creating_multiple_entries_increases_the_list(self):
        self.diary.unlock_diary("integer")
        self.diary.create_entry("Entry 1", "Body 1")
        self.diary.create_entry("Entry 2", "Body 2")
        self.diary.create_entry("Entry 3", "Body 3")
        self.assertEqual(3, self.diary.number_of_entries())

    def test_find_by_id_returns_correct_entry(self):
        self.diary.unlock_diary("integer")
        self.diary.create_entry("New Entry", "Hello world")
        self.diary.create_entry("Another Day", "We go Again")
        entry = self.diary.find_by_id(2)
        self.assertIsNotNone(entry)
        self.assertEqual("Another Day", entry.get_title_of_entry())

    def test_find_by_id_returns_none_for_non_existent_id(self):
        self.diary.unlock_diary("integer")
        self.assertIsNone(self.diary.find_by_id(99))

    def test_delete_entry_reduces_count(self):
        self.diary.unlock_diary("integer")
        self.diary.create_entry("Entry 1", "Body 1")
        self.diary.create_entry("Entry 2", "Body 2")
        self.diary.delete_entry(1)
        self.assertEqual(1, self.diary.number_of_entries())



    def test_delete_entry_raises_for_non_existent_id(self):
        self.diary.unlock_diary("integer")
        with self.assertRaises(ValueError):
            self.diary.delete_entry(99)



if __name__ == "__main__":
    unittest.main()