/* 微信用户会话表*/
CREATE TABLE IF NOT EXISTS `wx_user_session` (
  `id` bigint NOT NULL AUTO_INCREMENT,
  `user_id` varchar(256) NOT NULL DEFAULT '' COMMENT '用户ID',
  `state` tinyint(4) NOT NULL DEFAULT '1' COMMENT '1-food,2-emotion,99-初始',
  `data` text NOT NULL COMMENT 'session 数据',
  `latitude` double(10,6) NOT NULL DEFAULT '0.000000' COMMENT '纬度',
  `longitude` double(10,6) NOT NULL DEFAULT '0.000000' COMMENT '经度',
  `mod_timestamp_mils` BIGINT(15) NOT NULL DEFAULT '0' COMMENT '修改时间戳',
  PRIMARY KEY (`id`),
  UNIQUE KEY `user_id` (`user_id`)
) CHARSET=utf8mb4;
