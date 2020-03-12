package com.pcl.healthism.bussiness.emotion;

public class RespondManager {

    public static int STATE_CODE = 0;

    public final static String record_audio_tip = "请先录一段语音，说说您当前的心情吧~";
    public final static String label_last_audio = "请先标注您的上一段语音消息，";
    public final static String error_tip = "输入格式错误，请重新";
    public final static String finish_tip = "本次情绪记录已完成！";

    public final static String record_emotion_tip =
            "输入以下数字 (1~8)，选择您的情绪:\n " +
            "  1 :     中性\n " +
            "  2 :     愉悦\n " +
            "  3 :     忧伤\n " +
            "  4 :     生气\n " +
            "  5 :     焦虑/苦恼\n " +
            "  6 :     恐惧/害怕\n " +
            "  7 :     厌恶/烦躁\n" +
            "  8 :     沮丧/失望\n";

    public final static String record_emotion_err_tip =
            "输入格式错误，请重新输出数字1~8选择您的情绪:\n" +
                    "  1 :     中性\n " +
                    "  2 :     愉悦\n " +
                    "  3 :     忧伤\n " +
                    "  4 :     生气\n " +
                    "  5 :     焦虑/苦恼\n " +
                    "  6 :     恐惧/害怕\n " +
                    "  7 :     厌恶/烦躁\n" +
                    "  8 :     沮丧/失望\n";

    public final static String record_valence_tip =
            "输入以下数字 (1~5)，选择您的愉悦度:\n " +
                    "  1 :     非常不开心\n " +
                    "  2 :     不开心\n " +
                    "  3 :     一般\n " +
                    "  4 :     开心\n " +
                    "  5 :     非常开心\n " ;

    public final static String record_valence_err_tip =
            "输入格式错误，请重新输出数字1~5选择您的愉悦度:\n"+
                    "  1 :     非常不开心\n " +
                    "  2 :     不开心\n " +
                    "  3 :     一般\n " +
                    "  4 :     开心\n " +
                    "  5 :     非常开心\n ";

    public final static String record_arousal_tip =
            "输入以下数字 (1~5)，选择您活力值:\n " +
                    "  1 :     很低\n " +
                    "  2 :     低\n " +
                    "  3 :     一般\n " +
                    "  4 :     高\n " +
                    "  5 :     很高\n " ;

    public final static String record_arousal_err_tip =
            "输入格式错误，请重新输出数字1~5选择您的活力值:\n" +
                    "  1 :     很低\n " +
                    "  2 :     低\n " +
                    "  3 :     一般\n " +
                    "  4 :     高\n " +
                    "  5 :     很高\n " ;

}
