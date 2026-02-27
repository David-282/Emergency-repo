from diaries import Diaries

diaries = Diaries()
current_diary = None


def main():
    running = True
    while running:
        print_main_menu()
        choice = read_int()

        match choice:
            case 1:
                create_diary()
            case 2:
                open_diary()
            case 3:
                delete_diary()
            case 4:
                print(f"Total diaries: {diaries.get_number_of_diaries()}")
            case 0:
                running = False
                print("Exiting Diary App.")
            case _:
                print("Invalid option")


def print_main_menu():
    print("\n=== DIARY APP ===")
    print("1. Create diary")
    print("2. Open diary")
    print("3. Delete diary")
    print("4. Total diaries")
    print("0. Exit")
    print("Choose option: ", end="")


def create_diary():
    try:
        name = input("Enter Username: ").strip()
        password = input("Enter password: ").strip()
        diaries.add_diary(name, password)
        print("Diary created successfully!")
    except ValueError as e:
        print(e)


def open_diary():
    global current_diary

    name = input("Enter diary name: ").strip()
    diary = diaries.find_by_username(name)

    if diary is None:
        print("Diary not found!")
        return

    current_diary = diary
    in_diary_menu = True

    while in_diary_menu:
        print_diary_menu(current_diary)
        choice = read_int()

        match choice:
            case 1:
                unlock_diary()
            case 2:
                lock_diary()
            case 3:
                add_entry()
            case 4:
                view_entry()
            case 0:
                in_diary_menu = False
                current_diary = None
            case _:
                print("Invalid option")


def print_diary_menu(diary):
    status = "Locked" if diary.is_locked() else "Unlocked"
    print(f"\nDiary: {diary.get_username()} ({status})")
    print("1. Unlock diary")
    print("2. Lock diary")
    print("3. Add entry")
    print("4. View one entry")
    print("0. Back")
    print("Choose option: ", end="")


def unlock_diary():
    if not current_diary.is_locked():
        print("Diary already unlocked.")
        return

    password = input("Enter password to unlock: ").strip()
    try:
        current_diary.unlock_diary(password)
        print("Diary unlocked!")
    except ValueError as e:
        print(e)


def lock_diary():
    if current_diary.is_locked():
        print("Diary already locked.")
    else:
        current_diary.lock_diary()
        print("Diary locked!")


def add_entry():
    if current_diary.is_locked():
        print("Diary is locked! Unlock it first.")
        return

    title = input("Enter entry title: ").strip()
    body = input("Enter entry body: ").strip()

    try:
        current_diary.create_entry(title, body)
        print("Entry added!")
    except (ValueError, RuntimeError) as e:
        print(e)


def view_entry():
    if current_diary.is_locked():
        print("Diary is locked! Unlock it first.")
        return

    print("Enter entry ID to view: ", end="")
    entry_id = read_int()

    try:
        entry = current_diary.find_by_id(entry_id)
        if entry is None:
            print("Entry not found!")
        else:
            print(f"Title: {entry.get_title_of_entry()}")
            print(f"Body:  {entry.get_body_of_entry()}")
    except (ValueError, RuntimeError) as e:
        print(e)


def delete_diary():
    name = input("Enter diary name: ").strip()
    password = input("Enter password: ").strip()

    try:
        diaries.delete(name, password)
        print("Diary deleted!")
    except ValueError as e:
        print(e)


def read_int():
    while True:
        try:
            return int(input())
        except ValueError:
            print("Please enter a valid number.")


if __name__ == "__main__":
    main()