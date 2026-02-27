from src.diary_app.entry import Entry


class Diary:

    def __init__(self, name: str, password: str):
        if password is None or password.strip() == "":
            raise ValueError("Password cannot be empty")

        self._validate_name(name)

        self._username = name.strip()
        self._password = password
        self._is_locked = True
        self._entries = []
        self._id = 1

    def is_locked(self) -> bool:
        return self._is_locked

    def unlock_diary(self, password: str):
        if self._password != password:
            raise ValueError("Incorrect password")
        self._is_locked = False

    def lock_diary(self):
        self._is_locked = True

    def get_username(self) -> str:
        return self._username

    def create_entry(self, title: str, body: str):
        self._validate_locked_state()

        entry = Entry(self._id, title, body)
        self._entries.append(entry)
        self._id += 1

    def delete_entry(self, entry_id: int):
        self._validate_locked_state()

        entry = self.find_by_id(entry_id)
        if entry is None:
            raise ValueError("Entry does not exist")

        self._entries.remove(entry)

    def update_entry(self, entry_id: int, title: str, body: str):
        self._validate_locked_state()

        entry = self.find_by_id(entry_id)
        if entry is None:
            raise ValueError("Entry does not exist")

        entry.set_title_of_entry(title)
        entry.set_body_of_entry(body)

    def number_of_entries(self) -> int:
        return len(self._entries)

    def find_by_id(self, entry_id: int):
        for entry in self._entries:
            if entry.get_entry_id() == entry_id:
                return entry
        return None

    def view_entry(self, entry_id: int):
        self._validate_locked_state()

        entry = self.find_by_id(entry_id)
        if entry is None:
            raise ValueError("Entry does not exist")

        return entry

    def get_entries(self):
        self._validate_locked_state()
        return self._entries.copy()

    def is_password_correct(self, password: str) -> bool:
        return self._password == password

    def _validate_locked_state(self):
        if self._is_locked:
            raise ValueError("Diary is locked")

    def _validate_name(self, name: str):
        if name is None or name.strip() == "":
            raise ValueError("Name cannot be empty")