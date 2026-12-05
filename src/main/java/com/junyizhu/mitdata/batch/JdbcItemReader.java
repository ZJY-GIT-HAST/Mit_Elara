package com.junyizhu.mitdata.batch;

import javax.sql.DataSource;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;

public class JdbcItemReader<T> implements ItemStreamReader<T>{


    private final DataSource dataSource;

    private Connection connection;

    private PreparedStatement preparedStatement;

    private ResultSet resultSet;

    private final RowMapper<T> rowMapper;

    private final StatementBinder statementBinder;

    private final String SQL;

    public JdbcItemReader(DataSource dataSource, String sql, RowMapper<T> rowMapper, StatementBinder statementBinder) {
        this.dataSource = dataSource;
        this.SQL = sql;
        this.rowMapper = rowMapper;
        this.statementBinder = statementBinder;
    }

    @Override
    public void open() throws Exception {

        if (connection != null) {
            throw new IllegalStateException(
                    "Reader 已经开启"
            );
        }

        this.connection = dataSource.getConnection();

        this.preparedStatement = connection.prepareStatement(SQL, ResultSet.TYPE_FORWARD_ONLY, ResultSet.CONCUR_READ_ONLY);

        statementBinder.bind(preparedStatement);

        this.preparedStatement.setFetchSize(Integer.MIN_VALUE);

        this.resultSet = preparedStatement.executeQuery();
    }

    @Override
    public T read() throws Exception {

        if (resultSet == null) {
            throw new IllegalStateException(
                    "ResultSet is null"
            );
        }

        if (!resultSet.next()) {
            return null;
        }

        T item = rowMapper.mapRow(resultSet);

        if (item == null) {
            throw new IllegalStateException("The value cannot be returned as null");
        }

        return item;
    }


    @Override
    public void close() throws Exception {

        try (
                Connection conn = this.connection;
                PreparedStatement pr = this.preparedStatement;
                ResultSet rs = this.resultSet
        ) {

        } finally {

            this.resultSet = null;
            this.preparedStatement = null;
            this.connection = null;
        }
    }
}
