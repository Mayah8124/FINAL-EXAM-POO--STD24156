package std24156.PROG2.POO;

import lombok.AllArgsConstructor;
import lombok.EqualsAndHashCode;
import lombok.Getter;

import java.util.Date;

@AllArgsConstructor
@Getter
@EqualsAndHashCode
public class Student {
    private final int id;
    private final String name;
    private final String lastName;
    private final Date birthDate;
    private final String email;
    private final String address;
    private final String phone;
    private final String group;
    private final Tutor tutor;
}
