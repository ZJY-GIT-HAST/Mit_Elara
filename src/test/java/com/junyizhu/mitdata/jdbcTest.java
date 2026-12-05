package com.junyizhu.mitdata;


import com.junyizhu.mitdata.batch.ChunkExecutor;
import com.junyizhu.mitdata.batch.ItemProcessor;
import com.junyizhu.mitdata.batch.ItemWriter;
import com.junyizhu.mitdata.batch.JdbcItemReader;
import com.junyizhu.mitdata.domain.dto.EmployeesDto;
import com.junyizhu.mitdata.domain.vo.empVo;
import com.junyizhu.mitdata.enums.EmpGenderEnum;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Qualifier;
import org.springframework.boot.test.context.SpringBootTest;

import javax.sql.DataSource;
import java.sql.*;
import java.time.LocalDate;


@SpringBootTest
public class jdbcTest {

    @Qualifier("empDataSource")
    @Autowired
    private DataSource empDataSource;

    @Qualifier("mitDataSource")
    @Autowired
    private DataSource mitDataSource;


    private static String sql = """
                SELECT 
                    emp_no,
                    birth_date,
                    first_name,
                    last_name,
                    gender,
                    hire_date 
                FROM employees
                order by emp_no
                limit ?
                """;

    @Test
    void testJdbc() {

        try (Connection connection =
                     empDataSource.getConnection();

             PreparedStatement statement =
                     connection.prepareStatement(sql);

             ResultSet resultSet =
                     statement.executeQuery()
        ) {

            while (resultSet.next()) {

                int empNo = resultSet.getInt("emp_no");

                Date birthDate = resultSet.getDate("birth_date");

                String firstName = resultSet.getString("first_name");

                String lastName = resultSet.getString("last_name");

                String gender = resultSet.getString("gender");

                Date hireDate = resultSet.getDate("hire_date");

                System.out.println("empNo = " + empNo + ", birthDate = " + birthDate + ", firstName = " + firstName + ", " +
                        "lastName = " + lastName + ", gender = " + gender + ", hireDate = " + hireDate);
            }

        } catch (SQLException e) {
            throw new RuntimeException(e);
        }
    }

    private void printResult(ResultSet resultSet) throws SQLException {
        int index = 0;
        while (resultSet.next()) {
            index++;
            int empNo = resultSet.getInt("emp_no");

            Date birthDate = resultSet.getDate("birth_date");

            String firstName = resultSet.getString("first_name");

            String lastName = resultSet.getString("last_name");

            String gender = resultSet.getString("gender");

            Date hireDate = resultSet.getDate("hire_date");

            System.out.println("序号="+index+",empNo = " + empNo + ", birthDate = " + birthDate + ", firstName = " + firstName + ", " +
                    "lastName = " + lastName + ", gender = " + gender + ", hireDate = " + hireDate);
        }
    }

    @Test
    void testStreaming() {

        try (Connection connection = empDataSource.getConnection();
             PreparedStatement statement = connection.prepareStatement(
                     sql,
                     ResultSet.TYPE_FORWARD_ONLY,
                     ResultSet.CONCUR_READ_ONLY);
        ) {
            statement.setFetchSize(4);
            statement.setInt(1, 12);

            try (ResultSet resultSet = statement.executeQuery()) {

                printResult(resultSet);
            }


        } catch (SQLException e) {
            throw new RuntimeException(e);
        }
    }

    @Test
    void testJdbcReader() {
        try (JdbcItemReader<empVo> reader = new JdbcItemReader<>(empDataSource, sql, result -> {

            EmpGenderEnum empGenderEnum = EmpGenderEnum.valueOf(result.getString("gender"));
            return new empVo(
                    result.getInt("emp_no"),
                    result.getDate("birth_date").toLocalDate(),
                    result.getString("first_name"),
                    result.getString("last_name"),
                    empGenderEnum,
                    result.getDate("hire_date").toLocalDate()
            );
        },ps -> ps.setInt(1, 450))) {

            reader.open();

            ChunkExecutor executor = new ChunkExecutor(100);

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

            ItemWriter<EmployeesDto> writer = items -> {
                System.out.println("当前批次：" + items.size());
            };

            executor.execute(reader, processor,writer);
        } catch (Exception e) {
            throw new RuntimeException(e);
        }
    }


    @Test
    void teSTransactional() throws SQLException {

        String sql = """
                INSERT INTO employees_sync_tx_test (emp_no, employee_name) VALUES (?, ?)
                """;

        try (Connection conn = mitDataSource.getConnection();
        ) {

            boolean autoCommit = conn.getAutoCommit();

            System.out.println("连接自动提交事务状态：" + autoCommit);


            conn.setAutoCommit(false);

            try {
                try (PreparedStatement ps = conn.prepareStatement(sql)) {

                    ps.setInt(1, 900001);
                    ps.setString(2, "Elara");

                    int rows = ps.executeUpdate();

                    System.out.println("sql 执行影响的行数：" + rows);

                    throw new RuntimeException("插入失败");

                }
                //conn.commit();

            } catch (Exception e) {
                conn.rollback();
                System.out.println("回滚成功");
            } finally {
                conn.setAutoCommit(autoCommit);
            }

        }

    }



}
