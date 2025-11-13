package task_3;

import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;

class GradeServiceTest {
    @Test
    void testAddValidGrade() {
        GradeService<Integer> service = new GradeService<>();
        service.addGrade(new StudentGrade<>("Daria", "Bio", 90));
        assertEquals(1, service.getAllGrades().size());
    }

    @Test
    void testAddInvalidGrade() {
        GradeService<Integer> service = new GradeService<>();
        assertThrows(InvalidGradeException.class, () -> service.addGrade(new StudentGrade<>("Daria", "PI", -5)));
    }

    @Test
    void testAverageGrade() {
        GradeService<Double> service = new GradeService<>();
        service.addGrade(new StudentGrade<>("Anna", "Math", 70.0));
        service.addGrade(new StudentGrade<>("Oleg", "Math", 90.0));
        double avg = service.getAverageBySubject("Math");
        assertEquals(80.0, avg);
    }

    @Test
    void testAverageGradeNoSubject() {
        GradeService<Integer> service = new GradeService<>();
        service.addGrade(new StudentGrade<>("Helen", "History", 60));
        assertThrows(IllegalArgumentException.class, () -> service.getAverageBySubject("Geography"));
    }

}
