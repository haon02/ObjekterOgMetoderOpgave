package model;

import java.util.ArrayList;

public class Team {
    public String name;
    public String room;


    public Team(String name, String room) {
        this.name = name;
        this.room = room;
    }

    ArrayList<String> students = new ArrayList<>();

    public void addStudent(Student student) {

    }
}

