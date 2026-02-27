package dairyApp;

import java.util.ArrayList;
import java.util.List;

public class Diaries {

    private List <Diary> diaries;
    public Diaries(){
    this.diaries = new ArrayList<>();
    }

    public void addDiary(String name,String password){
        if (findByUsername(name) != null) {
            throw new IllegalArgumentException("Username already exists");
        }
        Diary diary = new Diary(name,password);

        diaries.add(diary);
    }

    public Diary findByUsername (String username){
        if (username == null || username.trim().isEmpty()) {
            throw new IllegalArgumentException("Username cannot be empty");
        }
        for (Diary diary: diaries){
            if(diary.getUsername().equalsIgnoreCase(username)){
                return diary;
            }
        }
        return null;
    }

    public void delete (String username,String password){
        Diary diary= findByUsername(username);
        if (diary == null) {
            throw new IllegalArgumentException("Diary Does Not Exist ");

        }
        if (!diary.isPasswordCorrect(password)) {
            throw new IllegalArgumentException("Incorrect password");
        }


        diaries.remove(diary);
    }

    public int getNumberOfDiaries() {
        return diaries.size();
    }


}
