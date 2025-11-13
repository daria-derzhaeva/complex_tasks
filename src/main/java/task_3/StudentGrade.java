package task_3;

public class StudentGrade<T extends Number> {
    private final String studentName;
    private final String subject;
    private final T grade;

    public StudentGrade(String studentName, String subject, T grade) {
        this.studentName = studentName;
        this.grade = grade;
        this.subject = subject;
    }

    public String getStudentName() {
        return studentName;
    }

    public String getSubject() {
        return subject;
    }

    public T getGrade() {
        return grade;
    }


}
