package com.junyizhu.mitdata.batch;

@FunctionalInterface
public interface ItemReader<T> {

    T read() throws Exception;
}
