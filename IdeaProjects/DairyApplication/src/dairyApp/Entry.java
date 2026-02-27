package dairyApp;

import java.time.LocalDateTime;

public class Entry {
    private int entryId;
    private String titleOfEntry;
    private String bodyOfEntry;

    public Entry(int entryId,String titleOfEntry, String bodyOfEntry) {
        setTitleOfEntry(titleOfEntry);
        setBodyOfEntry(bodyOfEntry);
        this.entryId = entryId;
        Object dateCreated = LocalDateTime.now();
    }

    public String getTitleOfEntry() {
        return titleOfEntry;
    }

    public void setTitleOfEntry(String titleOfEntry) {
        validateUserInput(titleOfEntry,"Title Of Entry");
        this.titleOfEntry = titleOfEntry;
    }

    public String getBodyOfEntry() {
        return bodyOfEntry;
    }

    public void setBodyOfEntry(String bodyOfEntry) {
        validateUserInput(bodyOfEntry,"Body Of Entry");
        this.bodyOfEntry = bodyOfEntry;
    }

    public int getEntryId() {
        return entryId;
    }

    public void setEntryId(int entryId) {
        this.entryId = entryId;
    }

    private static void validateUserInput(String userInput,String instanceField) {
        if (userInput == null || userInput.trim().isEmpty()) {
            throw new IllegalArgumentException(instanceField+ " Cannot be Empty");
        }

    }
}
