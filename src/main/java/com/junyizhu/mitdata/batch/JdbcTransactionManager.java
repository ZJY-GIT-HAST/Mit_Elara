package com.junyizhu.mitdata.batch;

import javax.sql.DataSource;
import java.sql.Connection;
import java.sql.SQLException;

public class JdbcTransactionManager implements AutoCloseable{


    private final DataSource dataSource;

    private Connection connection;

    private boolean originalAutoCommit;

    //true:启用标记 ，2.关闭
    private boolean active;

    public JdbcTransactionManager(DataSource dataSource) {
        this.dataSource = dataSource;
    }



    //开启事务
    public void begin() throws SQLException {
        if (connection != null) {
            throw new IllegalStateException("连接已经获取");
        }

        Connection conn = dataSource.getConnection();

        try {

            originalAutoCommit = conn.getAutoCommit();
            conn.setAutoCommit(false);

            this.connection = conn;

            this.active = true;

        } catch (SQLException e) {
            try {
                conn.close();
             } catch (SQLException ex) {
                e.addSuppressed(ex);
            }

            throw e;
        }
    }


    //获取连接
    public Connection getConnection() {
        if (connection == null || !active)
            throw new IllegalStateException("连接未获取");
        return connection;
    }

    //提交事务
    public void commit() throws SQLException {

        if (!active) {
            throw new IllegalStateException("当前没有活动的事务");
        }

        connection.commit();

        active = false;
    }

    //回滚事务
    public void rollback() throws SQLException {

        if (!active) {
            throw new IllegalStateException("当前没有活动的事务");
        }

        connection.rollback();

        active = false;
    }

    @Override
    public void close() throws Exception {

        if (connection == null) {
            return;
        }
        Connection conn = connection;

        //保存可能发生的异常
        SQLException failure = null;

        //1.如果事务是活动的，就回滚事务
        if (active) {

            try {
                conn.rollback();
                active = false;
            } catch (SQLException e) {
                failure = e;
            }
        }

        //2.只有事务已经结束，才能回复原始状态
        if (!active) {

            try {
                conn.setAutoCommit(originalAutoCommit);
            } catch (SQLException e) {
                failure = e;
            }

        }

        //3.无论前面的操作是否成功，都尝试进行关闭
        try {
            conn.close();
        } catch (SQLException e) {
            if (failure == null) {
                failure = e;
            } else {
                failure.addSuppressed(e);
            }
        }finally {
            //清理管理器内部状态
            connection = null;
            active = false;
        }

        if (failure != null) {
            throw failure;
        }

    }
}


