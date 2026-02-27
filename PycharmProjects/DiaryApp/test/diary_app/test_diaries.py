from unittest import TestCase

from src.diary_app.diaries import Diaries

import unittest
# from src.diary_app.diaires import Diaries

class DiariesTest(unittest.TestCase):

    def setUp(self):
        self.diaries = Diaries()

    def test_initial_diary_count_is_zero(self):
        self.assertEqual(0, self.diaries.get_number_of_diaries())

    def test_add_diary_increases_count(self):
        self.assertEqual(0, self.diaries.get_number_of_diaries())
        self.diaries.add_diary("Alice", "pass1")
        self.assertEqual(1, self.diaries.get_number_of_diaries())

    def test_add_multiple_diaries(self):
        self.diaries.add_diary("Alice", "pass1")
        self.diaries.add_diary("Bob", "pass2")
        self.diaries.add_diary("Carol", "pass3")
        self.assertEqual(3, self.diaries.get_number_of_diaries())

    def test_add_diary_raises_for_duplicate_username(self):
        self.diaries.add_diary("david", "pass1")
        with self.assertRaises(ValueError):
            self.diaries.add_diary("david", "pass2")

    def test_find_by_username_returns_correct_diary(self):
        self.diaries.add_diary("david", "pass1")
        diary = self.diaries.find_by_username("david")
        self.assertIsNotNone(diary)
        self.assertEqual("david", diary.get_username())

    def test_find_by_username_returns_none_if_username_not_found(self):
        self.assertIsNone(self.diaries.find_by_username("samuel"))

    def test_find_by_username_raises_when_blank(self):
        with self.assertRaises(ValueError):
            self.diaries.find_by_username("  ")

    def test_delete_diary_reduces_count(self):
        self.assertEqual(0, self.diaries.get_number_of_diaries())
        self.diaries.add_diary("Davis", "2345")
        self.diaries.add_diary("Alice", "pass1")
        self.diaries.delete("Alice", "pass1")
        self.assertEqual(1, self.diaries.get_number_of_diaries())

    def test_delete_diary_raises_for_non_existent_username(self):
        with self.assertRaises(ValueError):
            self.diaries.delete("power", "pass")

    def test_delete_diary_raises_for_wrong_password(self):
        self.diaries.add_diary("Alice", "pass1")
        with self.assertRaises(ValueError):
            self.diaries.delete("Alice", "wrongpass")

    def test_delete_diary_does_not_affect_other_diaries(self):
        self.diaries.add_diary("Alice", "pass1")
        self.diaries.add_diary("Bob", "pass2")
        self.diaries.delete("Alice", "pass1")
        self.assertEqual(1, self.diaries.get_number_of_diaries())
        self.assertIsNotNone(self.diaries.find_by_username("Bob"))

    if __name__ == "__main__":
        unittest.main()