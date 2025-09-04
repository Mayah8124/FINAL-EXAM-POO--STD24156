package std24156.PROG2.POO;


import lombok.AllArgsConstructor;
import lombok.EqualsAndHashCode;
import lombok.Getter;

import java.time.Instant;
import java.util.List;

@AllArgsConstructor
@Getter
@EqualsAndHashCode
public class Grade {
    private final double initialGrade;
    private final Instant creationDateTime;
    private final String motif;
    private final List<Course> courses;
    private final List<Student> students;
    private final List<Exam> exams;

}
