/* 龙岗体质问卷历史记录*/
CREATE TABLE IF NOT EXISTS `lg_mental_record_history` (
  `id` int NOT NULL AUTO_INCREMENT,
  `survey_id` int NOT  NULL  DEFAULT  '0' COMMENT '问卷ID',
  `id_card` char(18) NOT NULL DEFAULT '' COMMENT '身份证号',
  `answer_json` varchar(2048) NOT NULL DEFAULT '' COMMENT '答题记录',
  `score_json` varchar(256) NOT NULL DEFAULT '' COMMENT '各项体质得分json',
  `log_timestamp_mils` bigint NOT NULL DEFAULT '0' COMMENT '问卷填写时间戳',
  PRIMARY KEY (`id`),
  KEY `id_card` (`id_card`,`survey_id`)
) CHARSET=utf8mb4;

