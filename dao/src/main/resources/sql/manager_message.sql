/* 管理员消息*/
CREATE TABLE IF NOT EXISTS `manager_message` (
  `id` bigint NOT NULL AUTO_INCREMENT,
  `manager_id` varchar(32) NOT NULL DEFAULT '' COMMENT '管理员ID',
  `user_id` varchar(64) NOT NULL DEFAULT '' COMMENT '用户ID',
  `text` varchar(1024) NOT NULL DEFAULT '' COMMENT '文本',
  `status` tinyint(1) NOT NULL DEFAULT '0' COMMENT '0未删除，1已删除',
  `posted` tinyint(1) NOT NULL DEFAULT '0' COMMENT '0未推送，1已推送',
  `add_timestamp_mils` BIGINT(15) NOT NULL DEFAULT '0' COMMENT '添加时间戳',
  `mod_timestamp_mils` BIGINT(15) NOT NULL DEFAULT '0' COMMENT '修改时间戳',
  PRIMARY KEY (`id`),
  KEY `user` (`user_id`)
) CHARSET=utf8mb4