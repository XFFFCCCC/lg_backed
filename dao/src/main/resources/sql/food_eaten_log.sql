/* 食物记录*/
CREATE TABLE IF NOT EXISTS `food_eaten_log` (
  `log_id` int(11) NOT NULL AUTO_INCREMENT,
  `log_timestamp` bigint(20) NOT NULL DEFAULT '0' COMMENT '记录的时间戳',
  `message_id` bigint NOT NULL  DEFAULT  '0' COMMENT '消息ID',
  `user_id` varchar (256) NOT NULL DEFAULT '' COMMENT '用户账号',
  `user_mobile` char(16) NOT NULL DEFAULT '' COMMENT '用户手机号',
  `log_type` tinyint(4) NOT NULL DEFAULT '1' COMMENT '食物记录类型，1：文本 2：语音 3：图像',
  `log_content` varchar(1024) NOT NULL DEFAULT '' COMMENT '食物记录文本内容',
  `food_url` varchar(256) NOT NULL DEFAULT '' COMMENT '图片或语音存储的URL',
  `latitude` double(10,6) NOT NULL DEFAULT '0.000000' COMMENT '纬度',
  `longitude` double(10,6) NOT NULL DEFAULT '0.000000' COMMENT '经度',
  `food_name` varchar(64) NOT NULL DEFAULT '' COMMENT '食物名字',
  `desc_food_url` varchar(256) NOT NULL DEFAULT '' COMMENT '补充描述食物记录的图片路径',
  `weight` int(11) NOT NULL DEFAULT '0' COMMENT '重量，单位：克',
  `preference_star` int(11) NOT NULL DEFAULT '1' COMMENT '评分星级，【1-5】',
  `status` tinyint NOT NULL DEFAULT '0' COMMENT '状态，0为正常，1为已删除',
  PRIMARY KEY (`log_id`),
  KEY `user` (`user_id`)
) CHARSET=utf8mb4