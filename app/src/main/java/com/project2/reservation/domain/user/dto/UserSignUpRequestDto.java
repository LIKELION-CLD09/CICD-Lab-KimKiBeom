package com.project2.reservation.domain.user.dto;

import lombok.Getter;
import lombok.Setter;
import lombok.AllArgsConstructor;
import lombok.NoArgsConstructor;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Email;
import com.project2.reservation.domain.user.enums.Role;
import jakarta.validation.constraints.Size;

@Getter
@Setter
@AllArgsConstructor
@NoArgsConstructor
public class UserSignUpRequestDto {
    @NotNull
    @Email
    private String email;

    @NotNull
    private String employeeNo;

    @NotNull
    @Size(min = 8, max = 20)
    private String password;

    @NotNull
    private String name;

    private String department;
}