/* 用户报告记录表*/

CREATE TABLE IF NOT EXISTS `user_report` (
  `id` bigint NOT NULL AUTO_INCREMENT,
  `user_id` varchar(64) NOT NULL DEFAULT '' COMMENT '用户ID',
  `type` tinyint(4) NOT NULL DEFAULT '1' COMMENT '报告类型，1：日报 2：周报',
  `begin_date` int NOT NULL DEFAULT '0' COMMENT '开始日期，对于日报，开始日期等于结束日期yyyyMMdd',
  `end_date` int NOT NULL DEFAULT '0' COMMENT '结束日期，对于日报，开始日期等于结束日期yyyyMMdd',
  `report_url` varchar(256) NOT NULL DEFAULT '' COMMENT '报告url',
  `mod_timestamp_mils` BIGINT(15) NOT NULL DEFAULT '0' COMMENT '修改时间戳',
  PRIMARY KEY (`id`),
  KEY `user_date` (`user_id`,`end_date`)
) CHARSET=utf8mb4;
