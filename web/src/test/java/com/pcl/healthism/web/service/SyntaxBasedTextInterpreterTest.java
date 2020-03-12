package com.pcl.healthism.web.service;

import com.pcl.healthism.bussiness.food.TextInterpreter;
import com.pcl.healthism.web.RobotApplication;
import org.junit.Test;
import org.junit.runner.RunWith;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.test.context.junit4.SpringRunner;

@RunWith(SpringRunner.class)
@SpringBootTest(classes = RobotApplication.class, webEnvironment = SpringBootTest.WebEnvironment.RANDOM_PORT)
public class SyntaxBasedTextInterpreterTest {
    private static Logger logger = LoggerFactory.getLogger(SyntaxBasedTextInterpreterTest.class);

    @Autowired
    private TextInterpreter textInterpreter;

    @Test
    public void testTextInterpreter() {
//        Assert.assertEquals(textInterpreter.solve("我吃了红烧肉").getIntent(), TextInterpreter.Intent.RECORD);
//        Assert.assertEquals(textInterpreter.solve("我吃了500克红烧肉").getIntent(), TextInterpreter.Intent.RECORD);
//        Assert.assertEquals(textInterpreter.solve("我吃了500克红烧肉，两星").getIntent(), TextInterpreter.Intent.RECORD);
//        Assert.assertEquals(textInterpreter.solve("我喝了200ml可口可乐，三星").getIntent(), TextInterpreter.Intent.RECORD);
//        Assert.assertEquals(textInterpreter.solve("我一周吃了多少东西？").getIntent(), TextInterpreter.Intent.QUERY);
//        Assert.assertEquals(textInterpreter.solve("我一周吃了什么？").getIntent(), TextInterpreter.Intent.QUERY);
//        Assert.assertEquals(textInterpreter.solve("我一周在附近1000米吃了什么？").getIntent(), TextInterpreter.Intent.QUERY);
//        Assert.assertEquals(textInterpreter.solve("").getIntent(), TextInterpreter.Intent.UNKNOWN);
//        Assert.assertEquals(textInterpreter.solve("我吃").getIntent(), TextInterpreter.Intent.UNKNOWN);
//        Assert.assertEquals(textInterpreter.solve("我很开心").getIntent(), TextInterpreter.Intent.UNKNOWN);
        TextInterpreter.Query query = textInterpreter.solve("我这个月在附近五百米吃了什么?").getData();
        logger.debug("我这个月在附近五百米吃了什么？ ({}, {})", query.getMeters(), query.getPeriod());

    }

    @Test
    public void testRecord() {
        logger.info("{}", (TextInterpreter.Record)textInterpreter.solve("我吃了100克红烧肉4星").getData());

        logger.info("{}", (TextInterpreter.Record)textInterpreter.solve("吃了100克红烧肉4星").getData());

        logger.info("{}", (TextInterpreter.Record)textInterpreter.solve("我吃了500克红烧肉，两星").getData());

        logger.info("{}", (TextInterpreter.Record)textInterpreter.solve("我喝了200ml可口可乐,200克苹果，三星").getData());


        logger.info("{}", (TextInterpreter.Record)textInterpreter.solve("吃了100克红烧肉4星").getData());


    }


}
