package std24156.PROG2.POO;


import lombok.AllArgsConstructor;
import lombok.EqualsAndHashCode;
import lombok.Getter;

import java.time.Instant;
import java.util.List;

@AllArgsConstructor
@Getter
@EqualsAndHashCode
public class Course {
    private final int id;
    private final String label;
    private final int credits;
    private final Teacher teacher;

    public Double getCourseGrade(Course course, Student student, Instant time) {
        return
    }


}
