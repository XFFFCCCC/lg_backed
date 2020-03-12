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
) CHARSET=utf8mb4