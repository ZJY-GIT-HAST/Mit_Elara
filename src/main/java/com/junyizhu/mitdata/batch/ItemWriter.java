package com.junyizhu.mitdata.batch;

import java.util.List;

@FunctionalInterface
public interface ItemWriter<T> {

    void write(List<T> items) throws Exception;
}
