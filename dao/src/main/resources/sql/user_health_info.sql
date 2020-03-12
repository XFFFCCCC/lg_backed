CREATE TABLE IF NOT EXISTS `user_health_info` (
  `id` int(11) NOT NULL AUTO_INCREMENT,
  `user_id` varchar(64) NOT NULL DEFAULT '' COMMENT '用户ID',
  `user_mobile` char(16) NOT NULL DEFAULT '' COMMENT '用户手机号',
  `birth_timestamp_secs` BIGINT(15) NOT NULL DEFAULT '0' COMMENT '出生unix时间戳：秒',
  `height` int(10) NOT NULL DEFAULT '0' COMMENT '身高 单位厘米',
  `weight` double(10,1) NOT NULL DEFAULT '0.0' COMMENT '体重，kg',
  `heat` double(10,2) NOT NULL DEFAULT '0.0' COMMENT '体温，度',
  `step`   int(10) NOT NULL DEFAULT '0' COMMENT '步数',
  `sex` TINYINT(3) NOT NULL DEFAULT '1' COMMENT '性别：1 男，2 女',
  `blood_glucose` double(10,1) NOT NULL DEFAULT '0.0' COMMENT '血糖值',
  `physique_id` TINYINT(3) NOT NULL DEFAULT '0' COMMENT '体质ID',
  `intervention_programs` varchar(64) NOT NULL DEFAULT '' COMMENT '逗号隔开的干预方案ID',
  `add_timestamp_mils` BIGINT(15) NOT NULL DEFAULT '0' COMMENT '添加时间戳',
  `mod_timestamp_mils` BIGINT(15) NOT NULL DEFAULT '0' COMMENT '修改时间戳',
  PRIMARY KEY (`id`),
  UNIQUE KEY `user_id` (`user_id`),
  KEY `user_mobile` (`user_mobile`)
) CHARSET=utf8mb4