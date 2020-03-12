CREATE TABLE IF NOT EXISTS `user_health_info_history` (
  `id` int(11) NOT NULL AUTO_INCREMENT,
  `user_id` varchar(64) NOT NULL DEFAULT '' COMMENT '用户ID',
  `user_mobile` char(16) NOT NULL DEFAULT '' COMMENT '手机号',
  `type` varchar(32) NOT NULL DEFAULT '' COMMENT '变更用户健康信息类型，例如：birthday，height，weight etc',
  `data` varchar(1024) NOT NULL DEFAULT '' COMMENT '变更后的数据',
  `add_timestamp_mils` BIGINT(15) NOT NULL DEFAULT '0' COMMENT '添加时间戳',
  PRIMARY KEY (`id`),
  KEY `user_type` (`user_id`, `type`)
) CHARSET=utf8mb4