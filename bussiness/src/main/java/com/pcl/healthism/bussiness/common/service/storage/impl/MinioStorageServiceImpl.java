package com.pcl.healthism.bussiness.common.service.storage.impl;

import com.google.common.base.Preconditions;
import com.google.common.io.ByteStreams;
import com.pcl.healthism.bussiness.common.config.RobotConfig;
import com.pcl.healthism.bussiness.common.service.storage.StorageService;
import io.minio.MinioClient;
import okhttp3.ConnectionPool;
import okhttp3.OkHttpClient;
import okhttp3.logging.HttpLoggingInterceptor;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.stereotype.Service;

import java.io.*;
import java.util.UUID;
import java.util.concurrent.TimeUnit;

@Service
public class MinioStorageServiceImpl implements StorageService {

    private MinioClient client;

    private  String bucketName = "";

    private Logger logger = LoggerFactory.getLogger(MinioStorageServiceImpl.class);

    public MinioStorageServiceImpl(RobotConfig config) {
        try {
            //自定义okhttp client 启用链接池加速
            OkHttpClient okClient = new OkHttpClient.Builder()
                    .addInterceptor(new HttpLoggingInterceptor().setLevel(HttpLoggingInterceptor.Level.BASIC))
                    .connectTimeout(20, TimeUnit.SECONDS)
                    .callTimeout(60, TimeUnit.SECONDS)
                    .readTimeout(60, TimeUnit.SECONDS)
                    .retryOnConnectionFailure(true)
                    .connectionPool(new ConnectionPool(10, 1, TimeUnit.MINUTES))
                    .build();

            bucketName = config.getMinioBucket();
            client = new MinioClient(config.getMinioServer(), 0, config.getMinioKey(), config.getMinioSecret(), "", false, okClient);
            initMinio();
        } catch (Exception e) {
            logger.error("init minio client failed", e);
            //throw new IllegalStateException(e);
        }
    }


    private String realObjectName(String key) {
        int len = key.length();
        return String.format("%c/%c/%c/", key.charAt(len-3), key.charAt(len-2), key.charAt(len-1)) + key;
    }


    private void initMinio() throws Exception {
        if (!client.bucketExists(bucketName)) {
            client.makeBucket(bucketName);
        }

    }

    @Override
    public String put(byte[] data)  {
        Preconditions.checkArgument(data != null, "data shouldn't be null");
        Preconditions.checkState(client != null, "minio client not initialized");
        String objectName = KeyGenerator.JUUID.get();
        try {
            InputStream in = new ByteArrayInputStream(data);
            client.putObject(bucketName, realObjectName(objectName), in, (long)data.length,null, null,"application/octet-stream");
        } catch (Exception e) {
            e.printStackTrace();
        }
        return objectName;
    }

    @Override
    public String put(String filePath) {
        File file = new File(filePath);
        if (!file.exists()) {
            throw new IllegalArgumentException("file not found");
        }
        try {
            return put(new FileInputStream(file), file.length());
        } catch (FileNotFoundException e) {
            throw new IllegalArgumentException(e);
        }
    }

    @Override
    public String put(InputStream stream, long size) {
        Preconditions.checkArgument(stream != null, "data shouldn't be null");
        Preconditions.checkState(client != null, "minio client not initialized");
        String objectName = KeyGenerator.JUUID.get();
        try {
            client.putObject(bucketName, realObjectName(objectName), stream, size,null, null,"application/octet-stream");
            return objectName;
        } catch (Exception e) {
            logger.error("save object to minio error", e);
            throw new IllegalStateException(e);
        }
    }

    @Override
    public byte[] get(String key) {
        InputStream in = getStream(key);
        ByteArrayOutputStream out = new ByteArrayOutputStream();
        try {
            long totalBytes = ByteStreams.copy(in, out);
            logger.debug("data copy lengths: " + totalBytes);
            in.close();
            return out.toByteArray();
        } catch (IOException e) {
            throw new IllegalStateException(e);
        }
    }

    @Override
    public InputStream getStream(String key) {
        Preconditions.checkState(client != null, "minio client not initialized");
        try {
            return client.getObject(bucketName, realObjectName(key));
        } catch (Exception e) {
            throw new IllegalStateException(e);
        }
    }

    @Override
    public void get(String key, String targetFilePath) {
        Preconditions.checkState(client != null, "minio client not initialized");
        try {
            client.getObject(bucketName, realObjectName(key), targetFilePath);
        } catch (Exception e) {
            throw new IllegalStateException(e);
        }
    }

    @Override
    public String getUrl(String key) {
        Preconditions.checkState(client != null, "minio client not initialized");
        try {
            return client.getObjectUrl(bucketName, realObjectName(key));
        } catch (Exception e) {
            throw new IllegalStateException(e);
        }
    }

    private enum KeyGenerator {
        JUUID;
        public String get() {
            return UUID.randomUUID().toString().replace("-", "");
        }
    }
}
