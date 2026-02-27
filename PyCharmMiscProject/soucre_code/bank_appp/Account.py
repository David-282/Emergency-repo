
class Account:
    def __init__(self,pin):
        self._balance = 0
        self._pin = pin

    def check_balance(self,user_pin) -> int:
        if user_pin == self._pin:
            return self._balance
        return 0

    def withdraw(self, amount,user_pin) -> None:
        if amount <=0:
            self._balance += 0
        elif amount  < self._balance and user_pin == self._pin:
            self._balance -= amount
        else:
            self._balance +=0

    def deposit(self, amount,user_pin) -> None:
        if amount <=0:
            self._balance+=0
        elif amount > 0 and user_pin == self._pin:
             self._balance += amount
