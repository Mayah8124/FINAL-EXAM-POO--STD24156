package std24156.PROG2.POO;

import lombok.AllArgsConstructor;
import lombok.EqualsAndHashCode;
import lombok.Getter;

import java.time.LocalDate;
import java.util.Date;


@AllArgsConstructor
@Getter
@EqualsAndHashCode
public class Teacher {
    private final int id;
    private final String name;
    private final String lastName;
    private final LocalDate birthDate;
    private final String email;
    private final String phone;
    private final String speciality;
}
