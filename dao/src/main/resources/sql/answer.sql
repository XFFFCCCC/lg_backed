/*答卷表*/
CREATE TABLE IF NOT EXISTS `answer`(
  `id` int(11) NOT NULL AUTO_INCREMENT,
  `user_id` varchar (64) NOT NULL DEFAULT '' COMMENT '用户ID',
  `question_id` int(11) NOT NULL  COMMENT '问题ID',
  `answer_id` int(11) NOT NULL  COMMENT '选项ID',
  `survey_id`   int(11) NOT NULL  COMMENT '问卷编号',
  `invest_timestamp` bigint(20) NOT NULL DEFAULT '0' COMMENT '参与答题的时间戳',
  PRIMARY KEY (`id`),
  KEY `user_id` (`user_id`)
) CHARSET=utf8mb4;