package in.ac.adit.pwj.miniproject.students;

public class Graduate extends Student {
    public Graduate(String id, String name, int marks) {
        super(id, name, marks);
    }

    @Override
    public String getStudentType() {
        return "PG";
    }
}
