package com.junyizhu.mitdata.batch;


import java.sql.ResultSet;

@FunctionalInterface
public interface RowMapper<T> {

    T mapRow(ResultSet resultSet) throws Exception;
}
