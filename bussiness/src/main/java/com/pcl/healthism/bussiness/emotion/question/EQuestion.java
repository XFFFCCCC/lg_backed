package com.pcl.healthism.bussiness.emotion.question;

import java.util.Map;
import java.util.stream.Collectors;
import java.util.stream.Stream;

public interface EQuestion {
    //情绪类型
    enum Emotion {
        E1(1, "中性"),
        E2(2, "愉悦"),
        E3(3, "忧伤"),
        E4(4, "生气"),
        E5(5, "焦虑/苦恼"),
        E6(6, "恐惧/害怕"),
        E7(7, "厌恶/烦躁"),
        E8(8, "沮丧/失望")
        ;
        private int code;
        private String desc;

        Emotion(int code, String desc) {
            this.code = code;
            this.desc = desc;
        }

        private static Map<Integer, Emotion> enumMap;
        static {
            enumMap = Stream.of(values()).collect(Collectors.toMap(l -> l.code, l -> l));
        }

        public static Emotion from(int code) {
            return enumMap.getOrDefault(code, E1);
        }

        public static String tips() {
            Emotion[] emotions = values();
            Emotion first = emotions[0];
            Emotion last = emotions[emotions.length - 1];
            StringBuilder result = new StringBuilder(String.format("请输入以下数字 (%d~%d)，选择最符合您当前的情绪\n", first.code, last.code));
            for (Emotion item : emotions) {
                result.append(String.format("%d :  %s\n", item.code, item.desc));
            }
            return result.toString();
        }

        public static String errorTips() {
            return "输入错误，请选择合理选项范围!\n" + tips();
        }

        public static boolean okOption(int op) {
            return Stream.of(values()).anyMatch(l -> l.code == op);
        }

        public int getCode() {
            return code;
        }

        public String getDesc() {
            return desc;
        }
    }

    //愉悦度
    enum Valence {
        V1(1, "非常不开心"),
        V2(2, "不开心"),
        V3(3, "一般"),
        V4(4, "开心"),
        V5(5, "非常开心")
        ;
        private int code;
        private String desc;

        Valence(int code, String desc) {
            this.code = code;
            this.desc = desc;
        }

        private static Map<Integer, Valence> enumMap;
        static {
            enumMap = Stream.of(values()).collect(Collectors.toMap(l -> l.code, l -> l));
        }

        public static Valence from(int code) {
            return enumMap.getOrDefault(code, V1);
        }

        public static String tips() {
            Valence[] emotions = values();
            Valence first = emotions[0];
            Valence last = emotions[emotions.length - 1];
            StringBuilder result = new StringBuilder(String.format("请输入以下数字 (%d~%d)，选择最符合您当前的愉悦度\n", first.code, last.code));
            for (Valence item : emotions) {
                result.append(String.format("%d :  %s\n", item.code, item.desc));
            }
            return result.toString();
        }

        public static String errorTips() {
            return "输入错误，请选择合理选项范围!\n" + tips();
        }

        public static boolean okOption(int op) {
            return Stream.of(values()).anyMatch(l -> l.code == op);
        }

        public int getCode() {
            return code;
        }

        public String getDesc() {
            return desc;
        }
    }

    //疲劳程度
    enum Arousal {
        A1(1, "很轻松"),
        A2(2, "轻松"),
        A3(3, "稍累"),
        A4(4, "累"),
        A5(5, "很累"),
        ;
        private int code;
        private String desc;

        Arousal(int code, String desc) {
            this.code = code;
            this.desc = desc;
        }

        private static Map<Integer, Arousal> enumMap;
        static {
            enumMap = Stream.of(values()).collect(Collectors.toMap(l -> l.code, l -> l));
        }

        public static Arousal from(int code) {
            return enumMap.getOrDefault(code, A1);
        }

        public static String tips() {
            Arousal[] emotions = values();
            Arousal first = emotions[0];
            Arousal last = emotions[emotions.length - 1];
            StringBuilder result = new StringBuilder(String.format("请输入以下数字 (%d~%d)，选择最符合您的疲劳程度\n", first.code, last.code));
            for (Arousal item : emotions) {
                result.append(String.format("%d :  %s\n", item.code, item.desc));
            }
            return result.toString();
        }

        public static String errorTips() {
            return "输入错误，请选择合理选项范围!\n" + tips();
        }

        public static boolean okOption(int op) {
            return Stream.of(values()).anyMatch(l -> l.code == op);
        }

        public int getCode() {
            return code;
        }

        public String getDesc() {
            return desc;
        }
    }
}
