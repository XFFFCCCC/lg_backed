package com.pcl.healthism.bussiness.food.impl;

import com.pcl.healthism.bussiness.common.service.recognition.NaturalLanguageProcessing;
import com.pcl.healthism.bussiness.food.TextInterpreter;

import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.regex.Pattern;
import java.util.stream.Collectors;
import java.util.stream.Stream;

import static com.pcl.healthism.bussiness.common.tools.NumberTool.getIntegerFromLiteral;

class FoodRecordDependencyTree extends FoodDependencyTree {
    private static Pattern starPattern = Pattern.compile("([一二三四五]|[1-5])星");
    private static String[] kilograms = {"kg", "千克", "公斤", "l", "升", "公升"};
    private static String[] grams = {"g", "克", "ml", "cc", "毫升"};

    FoodRecordDependencyTree(NaturalLanguageProcessing nlp, String text) {
        super(nlp, text);
    }

    @Override
    TextInterpreter.Result solve() {
        if (dependencyTree == null) return UNKNOWN;

        Stream<Map<String, Integer>> foodWeightStream1 = dependencyTree.childrenStream(root)
                .filter(child -> child.getDependencyRelation().equals("HED") && isEatNode(child))
                .map(this::extractFoodWeightFromSentence);

        Stream<Map<String, Integer>> foodWeightStream2 = dependencyTree.childrenStream(root)
                .filter(child -> child.getDependencyRelation().equals("HED") && !isEatNode(child))
                .flatMap(child -> child.getChildren().stream())
                .flatMap(childId -> dependencyTree.getNodes().get(childId).getChildren().stream())
                .map(child -> dependencyTree.getNodes().get(child))
                .map(this::extractFoodWeightFromSentence);

        Map<String, Integer> foodWeight = mergeFoodWeight(foodWeightStream1, foodWeightStream2);

        if (foodWeight.isEmpty()) return UNKNOWN;

        TextInterpreter.Record record = new TextInterpreter.Record();
        record.setFoodWeight(foodWeight);
        return new TextInterpreter.Result(TextInterpreter.Intent.RECORD, record);
    }

    private Map<String, Integer> extractFoodWeightFromSentence(NaturalLanguageProcessing.DependencyTreeNode root) {
        Map<String, Integer> map = new HashMap<>();
        List<NaturalLanguageProcessing.DependencyTreeNode>  nodes = dependencyTree.childrenStream(root)
                .filter(child -> child.getPostag().equals("n") && !child.getWord().contains("星"))
                .collect(Collectors.toList());
        for (NaturalLanguageProcessing.DependencyTreeNode node : nodes) {
            map.putAll(extractFoodWeightFromVOB(node));
        }
        return map;
    }

    private Map<String, Integer> extractFoodWeightFromVOB(NaturalLanguageProcessing.DependencyTreeNode root) {
        Integer weight = dependencyTree.childrenStream(root)
                .filter(child -> child.getPostag().equals("q"))
                .flatMap(l -> dependencyTree.childrenStream(l))
                .filter(this::isNumberNode).findFirst().map(this::getFoodWeight).orElse(-1);
        String foodName = dependencyTree.childrenStream(root)
                .filter(child -> child.getDependencyRelation().equals("ATT"))
                .filter(node -> !isNumberNode(node) && node.getId() <= root.getId())
                .map(NaturalLanguageProcessing.DependencyTreeNode::getWord)
                .collect(Collectors.joining(""));
        return new HashMap<>();

//        List<Map<String, Integer>> tempList = new ArrayList<>();
//        Map<String, Integer> tempMap = new HashMap<>();
//        tempMap.put(foodName + root.getWord(), weight);
//        tempList.add(tempMap);
//        Stream<Map<String, Integer>> foodWeightStream2 = tempList.stream();
//
//        return mergeFoodWeight(foodWeightStream1, foodWeightStream2);
    }

    private int getFoodWeight(NaturalLanguageProcessing.DependencyTreeNode root) {
        int ratio = -1;
        String word = root.getWord().toLowerCase();

        for (String kilogram : kilograms) {
            if (word.endsWith(kilogram)) {
                word = word.substring(0, word.length() - kilogram.length());
                ratio = 1000;
            }
        }

        for (String gram : grams) {
            if (word.endsWith(gram)) {
                word = word.substring(0, word.length() - gram.length());
                ratio = 1;
            }
        }

        if (word.endsWith("m") && ratio == 1000) {
            word = word.substring(0, word.length() - "m".length());
            ratio = 1;
        }

        if (word.endsWith("斤")) {
            word = word.substring(0, word.length() - "斤".length());
            ratio = 500;
        }

        if (root.getPostag().equals("q")) {
            for (int childId : root.getChildren()) {
                NaturalLanguageProcessing.DependencyTreeNode child = dependencyTree.getNodes().get(childId);
                if (child.getPostag().equals("m") && child.getDependencyRelation().equals("QUN")) {
                    word = child.getWord();
                }
            }
        }

        return (int) Math.round(getIntegerFromLiteral(word.trim()) * ratio);
    }

    private boolean isEatNode(NaturalLanguageProcessing.DependencyTreeNode node) {
        return node.getPostag().equals("v") && (node.getWord().equals("吃") || node.getWord().equals("喝"));
    }

    private boolean isNumberNode(NaturalLanguageProcessing.DependencyTreeNode node) {
        return node.getPostag().equals("m") || node.getPostag().equals("q");
    }

    private boolean isStar(NaturalLanguageProcessing.DependencyTreeNode node) {
        return starPattern.matcher(node.getWord()).find();
    }

    private Map<String, Integer> mergeFoodWeight(Stream<Map<String, Integer>> foodWeightStream1,
                                                 Stream<Map<String, Integer>> foodWeightStream2) {
        return Stream.concat(foodWeightStream1, foodWeightStream2)
                .flatMap(map -> map.entrySet().stream())
                .collect(Collectors.groupingBy(Map.Entry::getKey, Collectors.summingInt(Map.Entry::getValue)));
    }

}