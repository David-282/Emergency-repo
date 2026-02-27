from src.diary_app.diary import Diary


class Diaries:

    def __init__(self):
        self._diaries = []

    def add_diary(self, name: str, password: str):
        if self.find_by_username(name) is not None:
            raise ValueError("Username already exists")

        diary = Diary(name, password)
        self._diaries.append(diary)

    def find_by_username(self, username: str):
        if username is None or username.strip() == "":
            raise ValueError("Username cannot be empty")

        for diary in self._diaries:
            if diary.get_username().lower() == username.lower():
                return diary

        return None

    def delete(self, username: str, password: str):
        diary = self.find_by_username(username)

        if diary is None:
            raise ValueError("Diary Does Not Exist")

        if not diary.is_password_correct(password):
            raise ValueError("Incorrect password")

        self._diaries.remove(diary)

    def get_number_of_diaries(self):
        return len(self._diaries)