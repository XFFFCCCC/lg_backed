/* 用户消息*/
CREATE TABLE IF NOT EXISTS `user_message` (
  `id` bigint NOT NULL AUTO_INCREMENT,
  `user_id` varchar(128) NOT NULL DEFAULT '' COMMENT '用户ID',
  `user_mobile` char(16) NOT NULL DEFAULT '' COMMENT '用户手机号',
  `client` tinyint(3) NOT NULL DEFAULT '0' COMMENT '消息客户端来源,0 app，1 微信公众号，2 微信小程序',
  `type` tinyint(4) NOT NULL DEFAULT '1' COMMENT '食物记录类型，1：文本 2：语音 3：图像',
  `text` varchar(1024) NOT NULL DEFAULT '' COMMENT '文本',
  `url` varchar(128) NOT NULL DEFAULT '' COMMENT '资源存储路径',
  `latitude` double(10,6) NOT NULL DEFAULT '0.000000' COMMENT '纬度',
  `longitude` double(10,6) NOT NULL DEFAULT '0.000000' COMMENT '经度',
  `has_replied` tinyint(1) NOT NULL DEFAULT '0' COMMENT '0 未回复，1已回复',
  `status` tinyint(1) NOT NULL DEFAULT '0' COMMENT '0未删除，1已删除',
  `add_timestamp_mils` BIGINT(15) NOT NULL DEFAULT '0' COMMENT '添加时间戳',
  `mod_timestamp_mils` BIGINT(15) NOT NULL DEFAULT '0' COMMENT '修改时间戳',
  PRIMARY KEY (`id`),
  KEY `user` (`user_id`)
) CHARSET=utf8mb4;