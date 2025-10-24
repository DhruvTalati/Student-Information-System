package in.ac.adit.pwj.miniproject.students;

import java.io.Serializable;

public abstract class Student implements Serializable {
    protected String studentId;
    protected String studentName;
    protected int marks;

    public Student(String id, String name, int marks) {
        this.studentId = id;
        this.studentName = name;
        this.marks = marks;
    }

    public String getId() {
        return studentId;
    }

    public String getName() {
        return studentName;
    }

    public int getMarks() {
        return marks;
    }

    public abstract String getStudentType();

    public String getGrade() {
        if (marks >= 90) return "A";
        else if (marks >= 75) return "B";
        else if (marks >= 60) return "C";
        else return "D";
    }

    @Override
    public String toString() {
        return "[" + getStudentType() + "] ID: " + studentId + ", Name: " + studentName + ", Marks: " + marks + ", Grade: " + getGrade();
    }
}
