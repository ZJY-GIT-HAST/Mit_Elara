package com.junyizhu.mitdata;

import com.junyizhu.mitdata.batch.ItemProcessor;
import com.junyizhu.mitdata.domain.dto.EmployeesDto;
import com.junyizhu.mitdata.domain.vo.empVo;
import com.junyizhu.mitdata.enums.EmpGenderEnum;
import org.junit.jupiter.api.Test;
import org.springframework.boot.test.context.SpringBootTest;

import java.time.LocalDate;

@SpringBootTest
public class ItemProcessorTest {

    @Test
    void Testprocess() {

        ItemProcessor<empVo, EmployeesDto> processor = emp -> {

            //1.获取员工编码转换为 String
            String empNo = emp.empNo().toString();

            //2.拼接fistName 和 lastName
            String empName = emp.firstName() + " " + emp.lastName();
            //3.将 M 转换成男， F转换成女
            String gender = emp.gender().getValue();

            LocalDate localDate = emp.birthDate();
            LocalDate hireDate = emp.hireDate();
            //4.创建 EmployeeDTO 并返回
            return new EmployeesDto(empNo, empName, gender, localDate, hireDate);

        };

    }



}
