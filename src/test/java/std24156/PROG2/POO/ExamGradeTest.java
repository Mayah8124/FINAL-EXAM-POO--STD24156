package std24156.PROG2.POO;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import java.time.Instant;
import java.time.LocalDate;
import java.util.List;

import static org.junit.jupiter.api.Assertions.assertEquals;

public class ExamGradeTest {
    private Exam exam;
    private Student student;


    @BeforeEach
    void setUp() {
        var grade1 = new Grade(
            11.2,Instant.parse("2025-01-01T08:00:00Z"),"bonus"

        );

        var grade2 = new Grade(
                11.4,Instant.parse("2025-02-01T08:00:00Z"),"bonus"
        );

        var Toky = new Teacher(
                1,"Denis","Toky",LocalDate.of(1990, 9, 4),"toky@gmail.com","0348384988","info"
        );

        var tutor = new Tutor(
                1,"Manon","dubois", LocalDate.of(1980, 9, 4),"manon@gmial.com","029818766","parent"
        );

        student = new Student(
                1,"alice","dupont", LocalDate.of(2000, 9, 4),"alice@gmail.com","ivato","03392928354","K1",tutor
        );

        var course1 = new Course(
                1,"PROG2",3,Toky
        );

        exam = new Exam(
                1,"final exam",course1,Instant.parse("2025-01-01T08:00:00Z"),3,List.of(grade2,grade1), List.of(student1,student2)
        );
    }

    @Test
    void getExamGrades() {
        assertEquals(11.2 , Exam.getExamGrade(exam,student , Instant.parse("2025-01-01T08:00:00Z") ))
    }
}
