package model;

public class Student {
    public String name;
    public boolean active;
    public int[] grades;


    public Student(String name, boolean active, int[] grades) {
        this.name = name;
        this.active = active;
        this.grades = grades;

    }

    public int findHighestGrade() {
        int max = grades[0];
        for (int i = 0; i < grades.length; i++) {
            if (grades[i] > max)
                max = grades[i];


        }
        return max;
    }

    public double findAverageGrade() {
        int sum = 0;
        for (int value : grades) {
            sum += value;
        }
        return (double) sum / grades.length;
    }
            System.out.println("SLET DENNE ");

}
