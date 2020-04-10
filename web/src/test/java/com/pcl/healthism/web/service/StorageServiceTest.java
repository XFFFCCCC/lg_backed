package com.pcl.healthism.web.service;

import com.pcl.healthism.bussiness.common.service.storage.StorageService;
import com.pcl.healthism.web.BaseTest;
import org.junit.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.reactive.function.client.WebClient;
import reactor.core.publisher.Mono;

import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;
import java.util.concurrent.atomic.AtomicInteger;

public class StorageServiceTest extends BaseTest {

    @Autowired
    private StorageService storageService;

    @Test
    public void testPut() {
        ExecutorService service = Executors.newFixedThreadPool(8);
        AtomicInteger counter = new AtomicInteger(0);
        AtomicInteger times = new AtomicInteger(0);
        long start = System.currentTimeMillis();
        final int fileCounts = 10;
        for (int i =0 ; i < fileCounts; i++) {
            service.submit(() -> {
                String name = storageService.put(new byte[100 * 1024]);
                System.out.println(storageService.getUrl(name));
                System.out.println("file name: " + name);
                counter.incrementAndGet();
            });
        }
        while (counter.get() < fileCounts) {
            try {
                Thread.sleep(100);
            } catch (InterruptedException e) {
                e.printStackTrace();
            }
        }
        long     end = System.currentTimeMillis();
        System.out.println("total time consumes about: " + (end - start));
    }

    @Test
    public void testGetInFile() {
        storageService.get("2ddf0f594fb341c48f9a4cc983f5f1b2", "aa");
    }


    @Test
    public void testGetUrl() {
        String url = storageService.getUrl("2ddf0f594fb341c48f9a4cc983f5f1b2");
        System.out.println("url is: " + url);
        WebClient.ResponseSpec rsp = WebClient.builder().baseUrl(url).build().get().uri("/").retrieve();
        Mono<byte[]> result = rsp.bodyToMono(byte[].class);
        System.out.println(result.block().length);
    }
}
