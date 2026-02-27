from datetime import datetime


class Entry:

    def __init__(self, entry_id: int, title_of_entry: str, body_of_entry: str):
        self._body_of_entry = None
        self._title_of_entry = None
        self._entry_id = entry_id
        self._date_created = datetime.now()
        self.set_title_of_entry(title_of_entry)
        self.set_body_of_entry(body_of_entry)



    def get_entry_id(self):
        return self._entry_id

    def get_title_of_entry(self):
        return self._title_of_entry

    def get_body_of_entry(self):
        return self._body_of_entry

    def get_date_created(self):
        return self._date_created


    def set_entry_id(self, entry_id: int):
        self._entry_id = entry_id

    def set_title_of_entry(self, title_of_entry: str):
        self._validate_user_input(title_of_entry, "Title Of Entry")
        self._title_of_entry = title_of_entry.strip()

    def set_body_of_entry(self, body_of_entry: str):
        self._validate_user_input(body_of_entry, "Body Of Entry")
        self._body_of_entry = body_of_entry.strip()


    def _validate_user_input(self, user_input: str, field_name: str):
        if user_input is None or user_input.strip() == "":
            raise ValueError(f"{field_name} Cannot be Empty")


    def __str__(self):
        return (
            f"Entry ID: {self._entry_id}\n"
            f"Title: {self._title_of_entry}\n"
            f"Body: {self._body_of_entry}\n"
            f"Date Created: {self._date_created.strftime('%Y-%m-%d %H:%M:%S')}"
        )