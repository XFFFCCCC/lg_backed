/*问题表*/
CREATE TABLE IF NOT EXISTS `question` (
  `id` int(11) NOT NULL AUTO_INCREMENT,
  `question_id` int(11) NOT NULL  COMMENT '问题ID',
  `question_type` char(16) NOT NULL DEFAULT '' COMMENT '问题类型',
  `question_desc` varchar(64) NOT NULL DEFAULT '' COMMENT '问题内容',
  `survey_id`   int(11) NOT NULL  COMMENT '问卷编号',
  PRIMARY KEY (`id`),
  UNIQUE KEY `question_survey` (`question_id`,`survey_id`)
) CHARSET=utf8mb4;