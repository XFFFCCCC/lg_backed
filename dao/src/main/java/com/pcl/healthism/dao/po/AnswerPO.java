package com.pcl.healthism.dao.po;

import lombok.Data;

@Data

/*答卷信息*/
public class AnswerPO {
    private int id;
    private String userId;                      // 用户Id
    private int surveyId;                       // 问卷Id
    private int questionId;                     // 问题Id
    private int optionId;                       // 选项Id
    private long investTimeStamp;              // 参与答题的时间戳
}
