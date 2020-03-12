package com.pcl.healthism.web;

import com.pcl.healthism.bussiness.common.config.RobotConfig;
import org.junit.Test;
import org.junit.runner.RunWith;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.test.context.junit4.SpringRunner;

@RunWith(SpringRunner.class)
@SpringBootTest(classes = RobotApplication.class, webEnvironment = SpringBootTest.WebEnvironment.RANDOM_PORT)
public class DemoApplicationTests {

	private final static Logger LOG = LoggerFactory.getLogger(DemoApplicationTests.class);

	@Autowired
	private RobotConfig robotConfig;

	@Test
	public void contextLoads() {
		System.out.println("hello");
	}

	@Test
	public void testRobotConfig() {
		LOG.info("config:{}", robotConfig);
	}




}
