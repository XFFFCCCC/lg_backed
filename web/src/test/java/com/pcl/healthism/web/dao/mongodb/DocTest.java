package com.pcl.healthism.web.dao.mongodb;

import com.pcl.healthism.dao.mongodb.mapper.DocMapper;
import com.pcl.healthism.dao.mongodb.po.DocPO;
import com.pcl.healthism.web.BaseTest;
import org.junit.Test;
import org.springframework.beans.factory.annotation.Autowired;

import java.util.ArrayList;
import java.util.List;
import java.util.Random;


public class DocTest extends BaseTest {

    @Autowired
    private DocMapper docMapper;

    @Test
    public void testQuery() {
        List<DocPO> docPOS = docMapper.findAll();
        logger.info("result={}", docPOS);
    }

    @Test
    public void testInsert() {
        DocPO docPO = new DocPO();
        docPO.setName("hm");
        docPO.setValue("niubility");
        DocPO n = docMapper.insert(docPO);
        logger.info("{}", n);
    }
    @Test
    public void testBatchInsert() {
        List<DocPO> docPOs = new ArrayList<>();
        Random random = new Random();
        for (int i=0; i < 10; i++) {
            DocPO d = new DocPO();
            d.setName("tt-" + random.nextInt());
            d.setValue("vv-" + random.nextInt());
        }
        List<DocPO> ns = docMapper.insert(docPOs);
        logger.info("{}", ns);
    }



}
