/* 事件记录*/
CREATE TABLE IF NOT EXISTS `event_log` (
  `id` bigint(20) NOT NULL AUTO_INCREMENT,
  `user_id` varchar(256) NOT NULL DEFAULT '' COMMENT '用户账号',
  `activity` varchar(64) NOT NULL  DEFAULT  '' COMMENT '活动类型',
  `start_timestap_mils` bigint NOT NULL DEFAULT '0' COMMENT '活动开始时间',
  `end_timestamp_mils` bigint NOT NULL DEFAULT '0' COMMENT '活动结束时间',
  `add_timestamp_mils` bigint NOT NULL DEFAULT '0' COMMENT '记录的时间戳',
  PRIMARY KEY (`id`),
  KEY `user` (`user_id`)
) CHARSET=utf8mb4