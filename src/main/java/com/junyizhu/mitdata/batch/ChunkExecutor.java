package com.junyizhu.mitdata.batch;

import java.util.ArrayList;
import java.util.List;

public class ChunkExecutor {

    //每批处理多少条数据
    private final int chunkSize;

    public ChunkExecutor(int chunkSize) {
        if (chunkSize <= 0) {
            throw new IllegalStateException(
                    "chunkSize 必须大于0"
            );
        }
        this.chunkSize = chunkSize;
    }


    //执行器
    public <I,O> void execute(
            ItemReader<I> reader,
            ItemProcessor<I, O> processor,
            ItemWriter<O> writer
    ) throws Exception {

        //处理数据容器
        List<O> chunk = new ArrayList<>(chunkSize);

        //当前处理的数据
        I item;

        //如果查询出的数据不为空，继续处理
        while ((item = reader.read()) != null) {


            O processedItem = processor.process(item);

            if (processedItem == null) {
                continue;
            }

            //将数据加入到处理容器
            chunk.add(processedItem);

            //如果处理容器已满，则写入数据
            if (chunk.size() == chunkSize) {
                writer.write(new ArrayList<>(chunk));
                chunk.clear();
            }
        }

        //容器数据还有冗余数据，继续执行写入，清空处理容器
        if (!chunk.isEmpty()) {
            writer.write(new ArrayList<>(chunk));
            chunk.clear();
        }
    }


}
