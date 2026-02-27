package dairyApp;


import java.util.ArrayList;
import java.util.List;

public class Diary {

    private String username;
    private String password;
    private boolean isLocked;
    private List<Entry> entries;
    private int id = 1;

    public Diary(String name, String password) {
        if (password == null || password.trim().isEmpty()) {
            throw new IllegalArgumentException("Password cannot be empty");
        }
        setUsername(name);
        this.isLocked = true;
        this.password = password;
        this.entries = new ArrayList<>();


    }

    public boolean isLocked() {
        return this.isLocked;
    }

    public void unlockDiary(String password) {
        if (!this.password.equals(password)){
            throw new IllegalArgumentException("Incorrect password");
        }
            this.isLocked = false;
    }

    public void lockDairy() {
        this.isLocked = true;

    }

    public String getUsername() {
        return username;
    }


    public void createEntry(String title, String body) {
        validatingLockDairy();

        Entry entry = new Entry(id++, title, body);

        entries.add(entry);

    }
    public void setUsername(String username) {

        isValidName(username);
        this.username = username.trim();
    }

    public void deleteEntry (int id) {
        validatingLockDairy();

        Entry entry = findById(id);
        if (entry == null) {
            throw new IllegalArgumentException("Entry does not exist");
        }
        entries.remove(entry);

    }

        public void updateEntry ( int id, String titleOfEntry, String bodyOfEntry){
            validatingLockDairy();

            Entry entry = findById(id);
            if (entry == null) {
                throw new IllegalArgumentException("Entry Does Not Exist ");

            }
            entry.setBodyOfEntry(bodyOfEntry);
            entry.setTitleOfEntry(titleOfEntry);
        }


        private static void isValidName (String name){
            if (name == null || name.trim().isEmpty()) {
                throw new IllegalArgumentException("Name cannot be empty");
            }
        }

        public int numberOfEntries() {
            return entries.size();
        }

        public   Entry findById ( int id){

            for (Entry entry : entries) {
                if (entry.getEntryId() == id) {
                    return entry;
                }
            }
            return null;

        }
    private void validatingLockDairy() {
        if (isLocked) {
            throw new IllegalStateException("Diary is locked");
        }
    }

    public boolean isPasswordCorrect(String password) {
        return this.password.equals(password);
    }

    public List<Entry> getEntries() {
        validatingLockDairy();
        return new ArrayList<>(entries);
    }

    public Entry viewEntry(int id) {
        validatingLockDairy();
        Entry entry = findById(id);
        if (entry == null) {
            throw new IllegalArgumentException("Entry does not exist");
        }
        return entry;
    }



        }
