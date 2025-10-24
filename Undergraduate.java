package in.ac.adit.pwj.miniproject.students;

public class Undergraduate extends Student {
    public Undergraduate(String id, String name, int marks) {
        super(id, name, marks);
    }

    @Override
    public String getStudentType() {
        return "UG";
    }
}
