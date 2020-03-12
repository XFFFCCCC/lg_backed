package com.pcl.healthism.dao.mapper;

import com.pcl.healthism.dao.po.EmotionRecordLogPO;
import org.apache.ibatis.annotations.Param;

import java.util.List;

public interface EmotionLogMapper {

    int insert(EmotionRecordLogPO emotionLog);

    EmotionRecordLogPO queryWithMessageId(@Param("id") long messageId);

    int update_self(EmotionRecordLogPO emotionLog);



    int update_emotion(@Param("Msg_id") long id, @Param("emotion_class") String emotion, @Param("status_flag") String status);

    int update_valence(@Param("Msg_id") long id, @Param("valence_class") String valence, @Param("status_flag") String status);

    int update_arousal(@Param("Msg_id") long id, @Param("arousal_class") String arousal, @Param("status_flag") String status);

    EmotionRecordLogPO queryLatest(@Param("userId") String userId);

    List<EmotionRecordLogPO> queryWithTime(@Param("startTime") long startTime,
                                           @Param("endTime") long endTime);


}
