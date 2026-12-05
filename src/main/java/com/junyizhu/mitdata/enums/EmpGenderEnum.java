package com.junyizhu.mitdata.enums;


import lombok.Getter;

@Getter
public enum EmpGenderEnum {

    M("M"),
    F("F");

    EmpGenderEnum(String value) {
        this.value = value;
    }

    private String value;
    }

