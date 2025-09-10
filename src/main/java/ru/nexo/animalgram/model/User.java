package ru.nexo.animalgram.model;

import jakarta.validation.constraints.Email;
import lombok.AllArgsConstructor;
import lombok.Getter;
import ru.nexo.animalgram.exteption.InvalidEmailException;

import java.time.LocalDate;
import java.util.Objects;

@Getter
@AllArgsConstructor
public class User {

    private final String email;
    private final String nickname;
    private final LocalDate birthdate;

    @Override
    public boolean equals(Object o) {
        if (this == o) return true;
        if (!(o instanceof User)) return false;
        User user = (User) o;
        return getEmail().equals(user.getEmail());
    }

    @Override
    public int hashCode() {
        return Objects.hash(getEmail());
    }
}
