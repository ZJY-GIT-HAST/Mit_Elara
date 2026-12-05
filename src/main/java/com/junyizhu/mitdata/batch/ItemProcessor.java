package com.junyizhu.mitdata.batch;

@FunctionalInterface
public interface ItemProcessor<I,O> {

    O process(I item);

}
