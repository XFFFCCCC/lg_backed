
/* 食物记录*/
CREATE TABLE IF NOT EXISTS `food_eaten_log` (
  `log_id` int(11) NOT NULL AUTO_INCREMENT,
  `log_timestamp` bigint(20) NOT NULL DEFAULT '0' COMMENT '记录的时间戳',
  `message_id` bigint NOT NULL  DEFAULT  '0' COMMENT '消息ID',
  `user_id` varchar (256) NOT NULL DEFAULT '' COMMENT '用户账号',
  `user_mobile` char(16) NOT NULL DEFAULT '' COMMENT '用户手机号',
  `log_type` tinyint(4) NOT NULL DEFAULT '1' COMMENT '食物记录类型，1：文本 2：语音 3：图像',
  `log_content` varchar(1024) NOT NULL DEFAULT '' COMMENT '食物记录文本内容',
  `food_url` varchar(256) NOT NULL DEFAULT '' COMMENT '图片或语音存储的URL',
  `latitude` double(10,6) NOT NULL DEFAULT '0.000000' COMMENT '纬度',
  `longitude` double(10,6) NOT NULL DEFAULT '0.000000' COMMENT '经度',
  `food_name` varchar(64) NOT NULL DEFAULT '' COMMENT '食物名字',
  `desc_food_url` varchar(256) NOT NULL DEFAULT '' COMMENT '补充描述食物记录的图片路径',
  `weight` int(11) NOT NULL DEFAULT '0' COMMENT '重量，单位：克',
  `preference_star` int(11) NOT NULL DEFAULT '1' COMMENT '评分星级，【1-5】',
  `status` tinyint NOT NULL DEFAULT '0' COMMENT '状态，0为正常，1为已删除',
  PRIMARY KEY (`log_id`),
  KEY `user` (`user_id`)
) CHARSET=utf8mb4;

/* 食物信息表，表中单位均是每100克对应食物的含量*/
CREATE TABLE IF NOT EXISTS `food_info` (
  `food_id` int(11) NOT NULL AUTO_INCREMENT,
  `food_name` varchar(64) NOT NULL DEFAULT '' COMMENT '食物名字',
  `calories` double(12,6) NOT NULL DEFAULT '0.000000' COMMENT '热量(大卡)',
  `carbohydrates` double(12,6) NOT NULL DEFAULT '0.000000' COMMENT '碳水化合物(克)',
  `fat` double(12,6) NOT NULL DEFAULT '0.000000' COMMENT '脂肪(克)',
  `protein` double(12,6) NOT NULL DEFAULT '0.000000' COMMENT '蛋白质(克)',
  `cellulose` double(12,6) NOT NULL DEFAULT '0.000000' COMMENT '纤维素(克)',
  PRIMARY KEY (`food_id`)
) CHARSET=utf8mb4;

CREATE TABLE IF NOT EXISTS `user_health_info` (
  `id` int(11) NOT NULL AUTO_INCREMENT,
  `user_id` varchar(64) NOT NULL DEFAULT '' COMMENT '用户ID',
  `user_mobile` char(16) NOT NULL DEFAULT '' COMMENT '用户手机号',
  `birth_timestamp_secs` BIGINT(15) NOT NULL DEFAULT '0' COMMENT '出生unix时间戳：秒',
  `height` int(10) NOT NULL DEFAULT '0' COMMENT '身高 单位厘米',
  `weight` double(10,1) NOT NULL DEFAULT '0.0' COMMENT '体重，kg',
  `step`   int(10) NOT NULL DEFAULT '0' COMMENT '步数',
  `sex` TINYINT(3) NOT NULL DEFAULT '1' COMMENT '性别：1 男，2 女',
  `blood_glucose` double(10,1) NOT NULL DEFAULT '0.0' COMMENT '血糖值',
  `physique_id` TINYINT(3) NOT NULL DEFAULT '0' COMMENT '体质ID',
  `intervention_programs` varchar(64) NOT NULL DEFAULT '' COMMENT '逗号隔开的干预方案ID',
  `add_timestamp_mils` BIGINT(15) NOT NULL DEFAULT '0' COMMENT '添加时间戳',
  `mod_timestamp_mils` BIGINT(15) NOT NULL DEFAULT '0' COMMENT '修改时间戳',
  PRIMARY KEY (`id`),
  UNIQUE KEY `user_id` (`user_id`),
  KEY `user_mobile` (`user_mobile`)
) CHARSET=utf8mb4;

CREATE TABLE IF NOT EXISTS `user_health_info_history` (
  `id` int(11) NOT NULL AUTO_INCREMENT,
  `user_id` varchar(64) NOT NULL DEFAULT '' COMMENT '用户ID',
  `user_mobile` char(16) NOT NULL DEFAULT '' COMMENT '手机号',
  `type` varchar(32) NOT NULL DEFAULT '' COMMENT '变更用户健康信息类型，例如：birthday，height，weight etc',
  `data` varchar(1024) NOT NULL DEFAULT '' COMMENT '变更后的数据',
  `add_timestamp_mils` BIGINT(15) NOT NULL DEFAULT '0' COMMENT '添加时间戳',
  PRIMARY KEY (`id`),
  KEY `user_type` (`user_id`, `type`)
) CHARSET=utf8mb4;

CREATE TABLE IF NOT EXISTS `user_message` (
  `id` bigint NOT NULL AUTO_INCREMENT,
  `user_id` varchar(128) NOT NULL DEFAULT '' COMMENT '用户ID',
  `user_mobile` char(16) NOT NULL DEFAULT '' COMMENT '用户手机号',
  `client` tinyint(3) NOT NULL DEFAULT '0' COMMENT '消息客户端来源,0 app，1 微信公众号，2 微信小程序',
  `type` tinyint(4) NOT NULL DEFAULT '1' COMMENT '食物记录类型，1：文本 2：语音 3：图像',
  `text` varchar(1024) NOT NULL DEFAULT '' COMMENT '文本',
  `url` varchar(128) NOT NULL DEFAULT '' COMMENT '资源存储路径',
  `latitude` double(10,6) NOT NULL DEFAULT '0.000000' COMMENT '纬度',
  `longitude` double(10,6) NOT NULL DEFAULT '0.000000' COMMENT '经度',
  `has_replied` tinyint(1) NOT NULL DEFAULT '0' COMMENT '0 未回复，1已回复',
  `status` tinyint(1) NOT NULL DEFAULT '0' COMMENT '0未删除，1已删除',
  `add_timestamp_mils` BIGINT(15) NOT NULL DEFAULT '0' COMMENT '添加时间戳',
  `mod_timestamp_mils` BIGINT(15) NOT NULL DEFAULT '0' COMMENT '修改时间戳',
  PRIMARY KEY (`id`),
  KEY `user` (`user_id`)
) CHARSET=utf8mb4;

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
) CHARSET=utf8mb4;

/* 用户角色*/
CREATE TABLE IF NOT EXISTS `user_role` (
  `user_id` varchar(64) NOT NULL DEFAULT '' COMMENT '用户ID',
  `role` tinyint(3) NOT NULL DEFAULT '1' COMMENT '用户角色类型，1 开发人员，2 患者',
  PRIMARY KEY (`user_id`)
) CHARSET=utf8mb4;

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

/* 微信用户角色*/
CREATE TABLE IF NOT EXISTS `wx_user_info` (
  `id` bigint NOT NULL AUTO_INCREMENT,
  `mp_open_id` varchar(256) NOT NULL DEFAULT '' COMMENT '用户公众号开放ID',
  `user_mobile` char(16) NOT NULL DEFAULT '' COMMENT '用户手机号',
  `nick_name` varchar(64) NOT NULL DEFAULT '' COMMENT '微信昵称',
  `sex` tinyint(3)  NOT NULL DEFAULT '0' COMMENT '性别表示：1，2等数字. 0未知',
  `language` VARCHAR(32) NOT NULL DEFAULT '' COMMENT '语言',
  `city` VARCHAR(32) NOT NULL DEFAULT '' COMMENT '城市',
  `province` VARCHAR (32) NOT NULL DEFAULT '' COMMENT '省',
  `country` VARCHAR (32) NOT NULL DEFAULT '' COMMENT '国家',
  `head_img_url` VARCHAR (256) NOT NULL DEFAULT '' COMMENT '头像图片',
  `subscribe_time` bigint NOT NULL DEFAULT '0' COMMENT '订阅时间',
  `subscribe_scene` VARCHAR (32) NOT NULL DEFAULT '' COMMENT '扫码场景',
  `union_id` VARCHAR (256) NOT NULL DEFAULT '' COMMENT '联合唯一ID,标识用户身份',
  `remark` VARCHAR (256) NOT NULL DEFAULT '' COMMENT '备注',
  `add_timestamp_mils` BIGINT(15) NOT NULL DEFAULT '0' COMMENT '添加时间戳',
  `mod_timestamp_mils` BIGINT(15) NOT NULL DEFAULT '0' COMMENT '修改时间戳',
  PRIMARY KEY (`id`),
  UNIQUE KEY `open_id` (`mp_open_id`),
  KEY `phone` (`user_mobile`)
) CHARSET=utf8mb4;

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

/*问卷表*/
CREATE TABLE IF NOT EXISTS `survey`(
   `id` int(11) NOT NULL AUTO_INCREMENT,
   `survey_id` int(11) NOT NULL  COMMENT '问卷ID',
   `survey_title` char(16) NOT NULL DEFAULT '' COMMENT '问卷名称',
   `survey_desc` varchar(64) NOT NULL DEFAULT '' COMMENT '问卷描述',
   PRIMARY KEY (`id`),
   UNIQUE KEY `survey_id` (`survey_id`)
)CHARSET=utf8mb4;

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

/* 龙岗体质问卷记录*/
CREATE TABLE IF NOT EXISTS `lg_survey_record` (
  `id` bigint NOT NULL AUTO_INCREMENT,
  `open_id` varchar(128) NOT NULL DEFAULT '' COMMENT '微信公众号ID',
  `survey_id` int NOT  NULL  DEFAULT  '0' COMMENT '问卷ID',
  `mobile` char(15) NOT NULL DEFAULT '' COMMENT '手机号',
  `id_card` char(18) NOT NULL DEFAULT '' COMMENT '身份证号',
  `name` varchar(64) NOT NULL DEFAULT '' COMMENT '姓名',
  `log_timestamp_mils` bigint NOT NULL DEFAULT '0' COMMENT '问卷填写时间戳',
  `physique` varchar(64) NOT NULL DEFAULT '' COMMENT '体质判别结果',
  `score_json` varchar(256) NOT NULL DEFAULT '' COMMENT '各项体质得分json',
  `add_timestamp_mils` BIGINT(15) NOT NULL DEFAULT '0' COMMENT '添加时间戳',
  `mod_timestamp_mils` BIGINT(15) NOT NULL DEFAULT '0' COMMENT '修改时间戳',
  PRIMARY KEY (`id`),
  UNIQUE KEY `id_card` (`id_card`,`survey_id`),
  KEY `open_id` (`open_id`, `survey_id`)
) CHARSET=utf8mb4;

/* 龙岗体质问卷历史记录*/
CREATE TABLE IF NOT EXISTS `lg_survey_record_history` (
  `id` bigint NOT NULL AUTO_INCREMENT,
  `open_id` varchar(128) NOT NULL DEFAULT '' COMMENT '微信公众号ID',
  `survey_id` int NOT  NULL  DEFAULT  '0' COMMENT '问卷ID',
  `mobile` char(15) NOT NULL DEFAULT '' COMMENT '手机号',
  `id_card` char(18) NOT NULL DEFAULT '' COMMENT '身份证号',
  `name` varchar(64) NOT NULL DEFAULT '' COMMENT '姓名',
  `answer_json` varchar(2048) NOT NULL DEFAULT '' COMMENT '答题记录',
  `physique` varchar(64) NOT NULL DEFAULT '' COMMENT '体质判别结果',
  `score_json` varchar(256) NOT NULL DEFAULT '' COMMENT '各项体质得分json',
  `log_timestamp_mils` bigint NOT NULL DEFAULT '0' COMMENT '问卷填写时间戳',
  PRIMARY KEY (`id`),
  KEY `id_card` (`id_card`,`survey_id`),
  KEY `open_id` (`open_id`, `survey_id`)
) CHARSET=utf8mb4;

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
) CHARSET=utf8mb4;

/* 微信用户会话表*/
CREATE TABLE IF NOT EXISTS `wx_user_session` (
  `id` bigint NOT NULL AUTO_INCREMENT,
  `user_id` varchar(256) NOT NULL DEFAULT '' COMMENT '用户ID',
  `state` tinyint(4) NOT NULL DEFAULT '1' COMMENT '1-food,2-emotion,99-初始',
  `data` text NOT NULL COMMENT 'session 数据',
  `latitude` double(10,6) NOT NULL DEFAULT '0.000000' COMMENT '纬度',
  `longitude` double(10,6) NOT NULL DEFAULT '0.000000' COMMENT '经度',
  `mod_timestamp_mils` BIGINT(15) NOT NULL DEFAULT '0' COMMENT '修改时间戳',
  PRIMARY KEY (`id`),
  UNIQUE KEY `user_id` (`user_id`)
) CHARSET=utf8mb4;

/* 情感记录*/
CREATE TABLE IF NOT EXISTS `emotion_log` (

  `log_id` bigint(20) NOT NULL AUTO_INCREMENT,
  `log_timestamp` bigint(20) NOT NULL DEFAULT '0' COMMENT '记录的时间戳',
  `message_id` bigint NOT NULL  DEFAULT  '0' COMMENT '消息ID',
  `user_id` varchar (256) NOT NULL DEFAULT '' COMMENT '用户账号',
  `user_mobile` char(16) NOT NULL DEFAULT '' COMMENT '用户手机号',
  `latitude` double(10,6) NOT NULL DEFAULT '0.000000' COMMENT '纬度',
  `longitude` double(10,6) NOT NULL DEFAULT '0.000000' COMMENT '经度',
  `audio_url` varchar(256) NOT NULL DEFAULT '' COMMENT '语音存储的URL',

  `emotion` varchar(15) NOT NULL DEFAULT 'default' COMMENT '离散情感',
  `valence` varchar(10) NOT NULL DEFAULT 'default' COMMENT '愉悦度',
  `arousal` varchar(10) NOT NULL DEFAULT 'default' COMMENT '活力值',

  `status` varchar(10) NOT NULL DEFAULT '-1' COMMENT '状态码： 0: 完成了此条记录；1: 写入语音url；2：更新了离散情感； 3：更新了valence',

  `q1` varchar(10) NOT NULL DEFAULT 'default' COMMENT 'question 1 心情',
  `q2` varchar(10) NOT NULL DEFAULT 'default' COMMENT 'question 2 疲劳',
  `q3` varchar(10) NOT NULL DEFAULT 'default' COMMENT 'question 3 运动种类',
  `q4` varchar(10) NOT NULL DEFAULT 'default' COMMENT 'question 4 运动时长',
  `q5` varchar(10) NOT NULL DEFAULT 'default' COMMENT 'question 5 食欲',
  `q6` varchar(10) NOT NULL DEFAULT 'default' COMMENT 'question 6 睡眠质量',
  `q7` varchar(10) NOT NULL DEFAULT 'default' COMMENT 'question 7 睡眠总时长',
  `q8` varchar(10) NOT NULL DEFAULT 'default' COMMENT 'question 8 备注',
  `q9` varchar(10) NOT NULL DEFAULT 'default' COMMENT 'question 9',
  `q10` varchar(10) NOT NULL DEFAULT 'default' COMMENT 'question 10',

  PRIMARY KEY (`log_id`),
  KEY `user` (`user_id`)
) CHARSET=utf8mb4;

/* 临时问卷答案*/
CREATE TABLE IF NOT EXISTS `cdc_answer` (
  `id` bigint NOT NULL AUTO_INCREMENT,
  `open_id` varchar(128) NOT NULL DEFAULT '' COMMENT '微信公众号ID',
  `survey_id` int NOT  NULL  DEFAULT  '0' COMMENT '问卷ID',
  `mobile` char(15) NOT NULL DEFAULT '' COMMENT '手机号',
  `id_card` char(18) NOT NULL DEFAULT '' COMMENT '身份证号',
  `name` varchar(64) NOT NULL DEFAULT '' COMMENT '姓名',
  `answer` varchar(10240) NOT NULL DEFAULT '' COMMENT '问卷答案',
  `timestamp` BIGINT(15) NOT NULL DEFAULT '0' COMMENT '添加时间戳',
  PRIMARY KEY (`id`),
  KEY `user` (`open_id`)
) CHARSET=utf8mb4;




