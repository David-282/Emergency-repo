package dairyApp;


import java.util.Scanner;

public class Main {

    private static Diaries diaries = new Diaries();
    private static Scanner scanner = new Scanner(System.in);
    private static Diary currentDiary = null;

    public static void main(String[] args) {

        boolean running = true;

        while (running) {
            printMainMenu();
            int choice = readInt();

            switch (choice) {
                case 1 -> createDiary();
                case 2 -> openDiary();
                case 3 -> deleteDiary();
                case 4 -> System.out.println("Total diaries: " + diaries.getNumberOfDiaries());
                case 0 -> {
                    running = false;
                    System.out.println("Exiting Diary App.");
                }
                default -> System.out.println("Invalid option");
            }
        }
    }

    private static void printMainMenu() {
        System.out.println("\n=== DIARY APP ===");
        System.out.println("1. Create diary");
        System.out.println("2. Open diary");
        System.out.println("3. Delete diary");
        System.out.println("4. Total diaries");
        System.out.println("0. Exit");
        System.out.print("Choose option: ");
    }

    private static void createDiary() {
        try {
            System.out.print("Enter Username: ");
            String name = scanner.nextLine();

            System.out.print("Enter password: ");
            String password = scanner.nextLine();

            diaries.addDiary(name, password);
            System.out.println("Diary created successfully!");
        } catch (Exception e) {
            System.out.println( e.getMessage());
        }
    }

    private static void openDiary() {
        System.out.print("Enter diary name: ");
        String name = scanner.nextLine();

        Diary diary = diaries.findByUsername(name);
        if (diary == null) {
            System.out.println("Diary not found!");
            return;
        }

        currentDiary = diary;

        boolean inDiaryMenu = true;

        while (inDiaryMenu) {
            printDiaryMenu(currentDiary);
            int choice = readInt();

            switch (choice) {
                case 1 -> unlockDiary();
                case 2 -> lockDiary();
                case 3 -> addEntry();
                case 4 -> viewEntry();
                case 0 -> {
                    inDiaryMenu = false;
                    currentDiary = null;
                }
                default -> System.out.println("Invalid option");
            }
        }
    }

    private static void printDiaryMenu(Diary diary) {
        System.out.println("\nDiary: " + diary.getUsername() + " (" + (diary.isLocked() ? "Locked" : "Unlocked") + ")");
        System.out.println("1. Unlock diary");
        System.out.println("2. Lock diary");
        System.out.println("3. Add entry");
        System.out.println("4. View one entry");
        System.out.println("0. Back");
        System.out.print("Choose option: ");
    }

    private static void unlockDiary() {
        if (!currentDiary.isLocked()) {
            System.out.println("Diary already unlocked.");
            return;
        }

        System.out.print("Enter password to unlock: ");
        String password = scanner.nextLine();

        try {
            currentDiary.unlockDiary(password);
            System.out.println("Diary unlocked!");
        } catch (Exception e) {
            System.out.println(e.getMessage());
        }
    }

    private static void lockDiary() {
        if (currentDiary.isLocked()) {
            System.out.println("Diary already locked.");
        } else {
            currentDiary.lockDairy();
            System.out.println("Diary locked!");
        }
    }

    private static void addEntry() {
        if (currentDiary.isLocked()) {
            System.out.println("Diary is locked! Unlock it first.");
            return;
        }

        System.out.print("Enter entry title: ");
        String title = scanner.nextLine();

        System.out.print("Enter entry body: ");
        String body = scanner.nextLine();

        try {
            currentDiary.createEntry(title, body);
            System.out.println("Entry added!");
        } catch (Exception e) {
            System.out.println( e.getMessage());
        }
    }

    private static void viewEntry() {
        if (currentDiary.isLocked()) {
            System.out.println("Diary is locked! Unlock it first.");
            return;
        }

        System.out.print("Enter entry ID to view: ");
        int id = readInt();

        try {
            Entry entry = currentDiary.findById(id);
            System.out.println("Title: " + entry.getTitleOfEntry());
            System.out.println("Body: " + entry.getBodyOfEntry());
        } catch (Exception e) {
            System.out.println( e.getMessage());
        }
    }

    private static void deleteDiary() {
        System.out.print("Enter diary name: ");
        String name = scanner.nextLine();

        System.out.print("Enter password: ");
        String password = scanner.nextLine();

        try {
            diaries.delete(name, password);
            System.out.println("Diary deleted!");
        } catch (Exception e) {
            System.out.println( e.getMessage());
        }
    }

    private static int readInt() {
        while (!scanner.hasNextInt()) {
            System.out.println("Please enter a valid number.");
            scanner.nextLine();
        }
        int value = scanner.nextInt();
        scanner.nextLine(); // consume newline
        return value;
    }
}