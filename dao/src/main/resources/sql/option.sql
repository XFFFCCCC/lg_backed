/*选项表*/
CREATE TABLE IF NOT EXISTS  `option`(
    `id` int(11) NOT NULL AUTO_INCREMENT,
    `option_id` int(11) NOT NULL  COMMENT '选项ID',
    `option_desc` varchar(64) NOT NULL DEFAULT '' COMMENT '选项内容',
    `question_id` int(11) NOT NULL COMMENT '问题ID',
    `survey_id` int(11) NOT NULL COMMENT '问卷ID',
    PRIMARY KEY (`id`),
    UNIQUE KEY `option_question_survey` (`option_id`,`question_id`,`survey_id`)
)CHARSET=utf8mb4;