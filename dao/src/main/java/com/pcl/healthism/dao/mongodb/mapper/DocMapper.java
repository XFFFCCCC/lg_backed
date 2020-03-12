package com.pcl.healthism.dao.mongodb.mapper;


import com.pcl.healthism.dao.mongodb.po.DocPO;
import org.springframework.data.mongodb.repository.MongoRepository;

public interface DocMapper extends MongoRepository<DocPO, String> {
}
