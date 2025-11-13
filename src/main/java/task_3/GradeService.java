package task_3;

import java.util.ArrayList;
import java.util.List;

public class GradeService<T extends Number> {
    private final List<StudentGrade<T>> grades = new ArrayList<>();

    public synchronized void addGrade(StudentGrade<T> grade) {
        if (grade.getGrade().doubleValue() < 0) {
            throw new InvalidGradeException("Grade cannot be negative");
        }
        grades.add(grade);
    }

    public synchronized double getAverageBySubject(String subject) {
        return grades.stream()
                .filter(g -> g.getSubject().equalsIgnoreCase(subject))
                .mapToDouble(g -> g.getGrade().doubleValue())
                .average()
                .orElseThrow(() -> new IllegalArgumentException("Subject not found"));
    }

    public List<StudentGrade<T>> getAllGrades() {
        return List.copyOf(grades);
    }

}
