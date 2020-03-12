/* 龙岗体质问卷记录*/
CREATE TABLE IF NOT EXISTS `lg_survey_record` (
  `id` bigint NOT NULL AUTO_INCREMENT,
  `open_id` varchar(128) NOT NULL DEFAULT '' COMMENT '微信公众号ID',
  `survey_id` int NOT  NULL  DEFAULT  '0' COMMENT '问卷ID',
  `mobile` char(15) NOT NULL DEFAULT '' COMMENT '手机号',
  `id_card` char(18) NOT NULL DEFAULT '' COMMENT '身份证号',
  `name` varchar(64) NOT NULL DEFAULT '' COMMENT '姓名',
  `log_timestamp_mils` bigint NOT NULL DEFAULT '0' COMMENT '问卷填写时间戳',
  `physique` varchar(64) NOT NULL DEFAULT '' COMMENT '体质判别结果',
  `score_json` varchar(256) NOT NULL DEFAULT '' COMMENT '各项体质得分json',
  `add_timestamp_mils` BIGINT(15) NOT NULL DEFAULT '0' COMMENT '添加时间戳',
  `mod_timestamp_mils` BIGINT(15) NOT NULL DEFAULT '0' COMMENT '修改时间戳',
  PRIMARY KEY (`id`),
  UNIQUE KEY `id_card` (`id_card`,`survey_id`),
  KEY `open_id` (`open_id`, `survey_id`)
) CHARSET=utf8mb4;

