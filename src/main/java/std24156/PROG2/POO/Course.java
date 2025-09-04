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
public class Course {
    private final int id;
    private final String label;
    private final int credits;
    private final Teacher teacher;
    private final List<Grade> grades;

    public Double getCourseGrade(Course course, Student student, Instant time) {
        return grades.stream()
                .filter(grade -> grade.getCourses().equals(course))
                .filter(grade -> grade.getStudents().equals(student))
                .filter(grade -> grade.getCreationDateTime().isBefore(time))
                .max(Comparator.comparingDouble(grades->grades.getInitialGrade()))
                .map(Grade::getInitialGrade)
                .get();
    }


}
