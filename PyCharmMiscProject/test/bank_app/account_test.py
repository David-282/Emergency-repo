import unittest
from bank_appp.Account import Account


class TestAccount(unittest.TestCase):

    def setUp(self):
        self._pension_account = Account(1234)

    def test_deposit_10k_changes_balance(self):
        self._pension_account.deposit(10_000,1234)

        balance = self._pension_account.check_balance(1234)
        self.assertEqual(10_000, balance)

    def test_withdraw_of_4k_changes_balance(self):
        self._pension_account.deposit(10_000,1234)

        self.assertEqual(10_000, self._pension_account.check_balance(1234))
        self._pension_account.withdraw(4_000, 1234)
        self.assertEqual(6_000, self._pension_account.check_balance(1234))

    def test_withdraw_of_2k_fails_if_balance_not_enough(self):
        self.assertEqual(0, self._pension_account.check_balance(1234))
        self._pension_account.deposit(1_000,1234)
        self._pension_account.withdraw(2_000, 1234)
        self.assertEqual(1_000, self._pension_account.check_balance(1234))

    def test_withdrawing_zero(self):
        self._pension_account.deposit(1000,1234)
        self.assertEqual(1000, self._pension_account.check_balance(1234))
        self._pension_account.withdraw(0, 1234)
        self.assertEqual(1000, self._pension_account.check_balance(1234))

    def test_withdrawing_twice(self):
        self._pension_account.deposit(10_000,1234)
        self.assertEqual(10_000, self._pension_account.check_balance(1234))
        self._pension_account.withdraw(5_000, 1234)
        self._pension_account.withdraw(2_000, 1234)
        self.assertEqual(3_000, self._pension_account.check_balance(1234))

    def test_deposit_twice(self):
        self._pension_account.deposit(10_000,1234)
        self._pension_account.deposit(1_000,1234)
        self.assertEqual(11_000, self._pension_account.check_balance(1234))

    def test_withdraw_more_than_balance(self):
        self._pension_account.deposit(1_000,1234)
        self.assertEqual(1_000, self._pension_account.check_balance(1234))
        self._pension_account.withdraw(2_000, 1234)

    def test_deposit_negative_amount(self):
        self._pension_account.deposit(1_000,1234)
        self.assertEqual(1_000, self._pension_account.check_balance(1234))
        self._pension_account.deposit(-1_000,1234)
        self.assertEqual(1_000, self._pension_account.check_balance(1234))

    def test_withdraw_negative_balance(self):
        self._pension_account.deposit(1_000,1234)
        self.assertEqual(1_000, self._pension_account.check_balance(1234))
        self._pension_account.withdraw(-1_000, 1234)
        self.assertEqual(1_000, self._pension_account.check_balance(1234))


if __name__ == '__main__':
    unittest.main()
