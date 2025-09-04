package std24156.PROG2.POO;

import lombok.AllArgsConstructor;
import lombok.EqualsAndHashCode;
import lombok.Getter;

import java.time.Instant;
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

}
