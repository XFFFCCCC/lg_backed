package com.pcl.healthism.dao.mongodb.po;

import lombok.Data;
import org.springframework.data.annotation.Id;
import org.springframework.data.mongodb.core.mapping.Document;

@Data
@Document(collection = "doc")
public class DocPO {
    @Id
    private String id;
    private String name;
    private String value;
}
