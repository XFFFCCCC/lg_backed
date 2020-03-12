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
) CHARSET=utf8mb4