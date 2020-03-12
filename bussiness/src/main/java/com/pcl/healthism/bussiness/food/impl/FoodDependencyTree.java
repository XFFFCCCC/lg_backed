package com.pcl.healthism.bussiness.food.impl;

import com.pcl.healthism.bussiness.common.service.recognition.NaturalLanguageProcessing;
import com.pcl.healthism.bussiness.food.TextInterpreter;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

abstract class FoodDependencyTree {
    private Logger logger = LoggerFactory.getLogger(FoodDependencyTree.class);

    NaturalLanguageProcessing.DependencyTree dependencyTree;
    NaturalLanguageProcessing.DependencyTreeNode root;
    static final TextInterpreter.Result UNKNOWN = new TextInterpreter.Result(TextInterpreter.Intent.UNKNOWN, null);

    FoodDependencyTree(NaturalLanguageProcessing nlp, String text) {
        this.dependencyTree = getDependencyTree(nlp, text);
        // 至少有一个节点
        this.root = dependencyTree.getNodes().get(0);
    }

    private NaturalLanguageProcessing.DependencyTree getDependencyTree(NaturalLanguageProcessing nlp, String text) {
        NaturalLanguageProcessing.DependencyTree result = null;
        try {
            result = nlp.asyncDependencyParsing(text).get();
        } catch (Exception e) {
            logger.error("error when running dependency parsing");
        }
        return result;
    }

    abstract TextInterpreter.Result solve();
}
