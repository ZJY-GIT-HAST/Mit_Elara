package com.junyizhu.mitdata.domain.entity;

import com.baomidou.mybatisplus.annotation.TableName;
import com.junyizhu.mitdata.enums.EmpGenderEnum;
import lombok.Data;
import lombok.Getter;

import java.time.LocalDate;


@Data
@TableName("employees")
public class employeesEntity {

    private Integer empNo;

    private LocalDate birthDate;

    private String firstName;

    private String lastName;

    private EmpGenderEnum gender;

    private LocalDate hireDate;

}
