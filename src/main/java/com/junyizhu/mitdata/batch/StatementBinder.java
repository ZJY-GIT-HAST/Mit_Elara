package com.junyizhu.mitdata.batch;

import java.sql.PreparedStatement;
import java.sql.SQLException;

@FunctionalInterface
public interface StatementBinder {

    void bind(PreparedStatement preparedStatement) throws SQLException;
}
