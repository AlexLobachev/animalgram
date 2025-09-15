package ru.nexo.animalgram.model;

import jakarta.validation.constraints.Email;
import lombok.AllArgsConstructor;
import lombok.EqualsAndHashCode;
import lombok.Getter;

import java.time.LocalDate;
import java.util.Objects;

@Getter
@AllArgsConstructor
@EqualsAndHashCode
public class User {
    @Email
    private final String email;
    @EqualsAndHashCode.Exclude
    private final String nickname;
    @EqualsAndHashCode.Exclude
    private final LocalDate birthdate;


}
