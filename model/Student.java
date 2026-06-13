package model;

public class Student extends User {
    private String studentId;
    private String department;

    public Student(String userId, String name, String email,
                   String password, String studentId, String department) {
        super(userId, name, email, password);
        this.studentId  = studentId;
        this.department = department;
    }

    @Override
    public String getRole() { return "Student"; }

    public String getStudentId()  { return studentId; }
    public String getDepartment() { return department; }

    @Override
    public String toString() {
        return super.toString() + " | Dept: " + department;
    }
}
