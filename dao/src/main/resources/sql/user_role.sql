/* 用户角色*/
CREATE TABLE IF NOT EXISTS `user_role` (
  `user_id` varchar(64) NOT NULL DEFAULT '' COMMENT '用户ID',
  `role` tinyint(3) NOT NULL DEFAULT '1' COMMENT '用户角色类型，1 开发人员，2 患者',
  PRIMARY KEY (`user_id`)
) CHARSET=utf8mb4;
