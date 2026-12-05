package com.junyizhu.mitdata.domain.dto;

import java.time.LocalDate;

public record EmployeesDto(
        String employeesCode,
        String employeesName,
        String gender,
        LocalDate birthDate,
        LocalDate hireDate
) {
}
