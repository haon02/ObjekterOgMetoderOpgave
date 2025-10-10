package model;

import java.util.ArrayList;

public class Team {
    public String name;
    public String room;
    private ArrayList<Student> students;


    public Team(String name, String room) {
        this.name = name;
        this.room = room;
        this.students = new ArrayList<>();

    }

    public void addStudent(Student student) {
        if (student != null) {
            students.add(student);
        }
    }

    public Student[] ActiveStudents() {
        ArrayList<Student> activeList = new ArrayList<>();
        for (Student s : students) {
            if (s != null && s.active) {
                activeList.add(s);
            }

        }
        return activeList.toArray(new Student[0]);
    }

    public void removeStudent(String name) {
        int i = 0;
        while (i < students.size()) {
            Student s = students.get(i);
            if (s != null && s.name.equals(name)) {
                students.remove(i);
                break;
            } else {
                i++;
            }
        }
    }

    public double findAverageGrade() {
        int sum = 0;
        int count = 0;
        for (Student s : students) {
            if (s != null && s.active) {
                for (int grade : s.grades) {
                    sum += grade;
                    count++;
                }
            }
        }
        return (double) sum / count;
    }
            System.out.println("SLET DENNE ");

}



