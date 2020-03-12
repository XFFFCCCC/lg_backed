/* 龙岗体质问卷历史记录*/
CREATE TABLE IF NOT EXISTS `lg_survey_record_history` (
  `id` bigint NOT NULL AUTO_INCREMENT,
  `open_id` varchar(128) NOT NULL DEFAULT '' COMMENT '微信公众号ID',
  `survey_id` int NOT  NULL  DEFAULT  '0' COMMENT '问卷ID',
  `mobile` char(15) NOT NULL DEFAULT '' COMMENT '手机号',
  `id_card` char(18) NOT NULL DEFAULT '' COMMENT '身份证号',
  `name` varchar(64) NOT NULL DEFAULT '' COMMENT '姓名',
  `answer_json` varchar(2048) NOT NULL DEFAULT '' COMMENT '答题记录',
  `physique` varchar(64) NOT NULL DEFAULT '' COMMENT '体质判别结果',
  `score_json` varchar(256) NOT NULL DEFAULT '' COMMENT '各项体质得分json',
  `log_timestamp_mils` bigint NOT NULL DEFAULT '0' COMMENT '问卷填写时间戳',
  PRIMARY KEY (`id`),
  KEY `id_card` (`id_card`,`survey_id`),
  KEY `open_id` (`open_id`, `survey_id`)
) CHARSET=utf8mb4;

