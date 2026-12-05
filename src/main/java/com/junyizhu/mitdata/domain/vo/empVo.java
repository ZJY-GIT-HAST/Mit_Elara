package com.junyizhu.mitdata.domain.vo;

import com.junyizhu.mitdata.enums.EmpGenderEnum;

import java.time.LocalDate;


public record empVo(

        Integer empNo,

        LocalDate birthDate,

        String firstName,
        String lastName,

        EmpGenderEnum gender,

        LocalDate hireDate
) {
}
