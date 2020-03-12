/*问卷表*/
CREATE TABLE IF NOT EXISTS `survey`(
    `id` int(11) NOT NULL AUTO_INCREMENT,
    `survey_id` int(11) NOT NULL  COMMENT '问卷ID',
    `survey_title` char(16) NOT NULL DEFAULT '' COMMENT '问卷名称',
    `survey_desc` varchar(64) NOT NULL DEFAULT '' COMMENT '问卷描述',
    PRIMARY KEY (`id`),
    UNIQUE  KEY `survey_id` (`survey_id`)
)CHARSET=utf8mb4;
