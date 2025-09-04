package std24156.PROG2.POO;

import lombok.AllArgsConstructor;
import lombok.EqualsAndHashCode;
import lombok.Getter;

import java.time.Instant;
import java.util.Comparator;
import java.util.List;

@AllArgsConstructor
@Getter
@EqualsAndHashCode
public class Exam {
    private final int id;
    private final String title;
    private final Course subject;
    private final Instant dateTime;
    private final int coefficient;
    private final List<Grade> grades;
    private final List<Student> students;

    public Double getExamGrade(Exam exam , Student student , Instant time) {
        return grades.stream()
                .filter(grade -> grade.getCreationDateTime().isBefore(time))
                .filter(grade -> grade.getStudents().equals(student))
                .filter(grade -> grade.getExams().equals(exam))
                .max(Comparator.comparing(Grade::getCreationDateTime))
                .map(Grade::getInitialGrade)
                .get();
    }
}
