/* 临时问卷答案*/
CREATE TABLE IF NOT EXISTS `cdc_answer` (
  `id` bigint NOT NULL AUTO_INCREMENT,
  `open_id` varchar(128) NOT NULL DEFAULT '' COMMENT '微信公众号ID',
  `survey_id` int NOT  NULL  DEFAULT  '0' COMMENT '问卷ID',
  `mobile` char(15) NOT NULL DEFAULT '' COMMENT '手机号',
  `id_card` char(18) NOT NULL DEFAULT '' COMMENT '身份证号',
  `name` varchar(64) NOT NULL DEFAULT '' COMMENT '姓名',
  `answer` varchar(10240) NOT NULL DEFAULT '' COMMENT '问卷答案',
  `timestamp` BIGINT(15) NOT NULL DEFAULT '0' COMMENT '添加时间戳',
  PRIMARY KEY (`id`),
  KEY `user` (`user_id`)
) CHARSET=utf8mb4;


