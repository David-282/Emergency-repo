import unittest

from Skeching.perfect_square import is_perfect_square


class TestIsPerfectSquare(unittest.TestCase):





    def test_should_return_true_when_row_and_colum_are_equal (self):
        numbers = [
            [5, 4, 1],
            [2, 6, 2],
            [3, 0, 7]
        ]

        self.assertTrue(is_perfect_square(numbers))

    def test_should_return_false_when_row_and_column_sums_do_not_match(self):
        numbers = [
            [1, 2],
            [3, 4]
        ]
        self.assertFalse(is_perfect_square(numbers))

    def test_should_return_false_if_the_not_a_balanced_square(self):
        numbers = [
            [5, 1],
            [0, 6, 9]
        ]
        self.assertFalse(is_perfect_square(numbers))



    def test_should_return_true_for_single_digit(self):
        numbers = [
            [7]
        ]
        self.assertTrue(is_perfect_square(numbers))



    def test_should_return_false_for_empty_list(self):
        numbers = []
        self.assertFalse(is_perfect_square(numbers))


if __name__ == "__main__":
    unittest.main()
