package com.junyizhu.mitdata;

public class ResourceTest implements AutoCloseable{


    public void open() {
        System.out.println("开启资源");
    }

    public void read() {
        System.out.println("读取资源");
    }

    @Override
    public void close() throws Exception {
        System.out.println("关闭资源");
    }

    static void main() throws Exception {
        try (ResourceTest resource = new ResourceTest()) {
            resource.open();
            resource.read();
        }
    }
}
