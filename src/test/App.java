package test;

import model.Student;
import model.Team;

public class App {
    public static void main(String[] args) {
        Team team1 = new Team("Best Team", "Room 1");
        team1.addStudent(new Student("Noah", true, new int[]{7, 9, 10}));
        team1.addStudent(new Student("Mads", true, new int[]{6, 7, 14}));
        team1.addStudent(new Student("Aisha", true, new int[]{10, 6, 16}));

        Team team2 = new Team("Worst Team", "Room 2");
        team2.addStudent(new Student("Haon", true, new int[]{4, 6, 2}));
        team2.addStudent(new Student("Sdam", true, new int[]{2, 3, 7}));
        team2.addStudent(new Student("Ahsia", false, new int[]{5, 3, 2}));

        System.out.println("Aktive studerende i " + team1.name + ":");
        for (Student s : team1.ActiveStudents()) {
            System.out.println(s.name);
        }
        System.out.println("Aktive studerende i " + team2.name + ":");
        for (Student s : team2.ActiveStudents()) {
            System.out.println(s.name);
        }
        System.out.println("Vi fjerner Mads fra " + team1.name);
        team1.removeStudent("Mads");

        System.out.println("Studerende tilbage på " + team1.name + ":");
        for (Student s : team1.ActiveStudents()) {
            System.out.println(s.name);
        }
        System.out.println("Lad os tilføje Mads tilbage på: " + team1.name);
        team1.addStudent(new Student("Mads", true, new int[]{7, 6, 10}));
        System.out.println("Studerende på " + team1.name + " efter at Mads er blevet tilføjet igen:");
        for (Student s : team1.ActiveStudents()) {
            System.out.println(s.name);
        }
        System.out.println("Den højest karakter hos Noah er: " + team1.ActiveStudents()[0].findHighestGrade());
        System.out.println("Den højeste Karakter hos Aisha er: " + team1.ActiveStudents()[1].findHighestGrade());
        System.out.println("Den højeste karakter hos Mads er: " + team1.ActiveStudents()[2].findHighestGrade());
        System.out.println("Noahs gennemsnit er: " + team1.ActiveStudents()[0].findAverageGrade());
        System.out.println("Aishas gennemsnit er: " + team1.ActiveStudents()[1].findAverageGrade());
        System.out.println("Mads' gennemsnit er: " + team1.ActiveStudents()[2].findAverageGrade());
        System.out.println();
        System.out.println("Gennemsnit for hele " + team1.name + " er " + team1.findAverageGrade());
        System.out.println("Gennemsnit for hele " + team2.name + " er " + team2.findAverageGrade());
        System.out.println("SLET DENNE ");
    }
}
