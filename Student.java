package problem;

public class Student {
    private String name;
    private int student_ID;
    private double mark;

    Student(){
        this.name = null;
        this.student_ID = 0;
        this.mark = 0.0;
    }
    Student( String name, int id, double mark){
        this.name = name;
        this.student_ID = id;
        this.mark = mark;
    }
}
