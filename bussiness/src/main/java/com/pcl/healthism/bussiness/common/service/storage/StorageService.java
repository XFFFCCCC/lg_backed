package com.pcl.healthism.bussiness.common.service.storage;

import java.io.InputStream;

public interface StorageService {

    String put(byte[] data);

    String put(String filePath);

    String put(InputStream stream, long size);

    String put(byte[] data, String extension);

    String put(String filePath, String extension);

    String put(InputStream stream, long size, String extension);

    byte[] get(String key);

    InputStream getStream(String key);

    void get(String key, String targetFilePath);

    String getUrl(String key);

    String getPath(String key);
}
