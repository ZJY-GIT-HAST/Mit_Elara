package com.junyizhu.mitdata.batch;

public interface ItemStreamReader<T> extends ItemReader<T>, AutoCloseable {


    void open() throws Exception;


    @Override
    default void close() throws Exception {

    }
}
