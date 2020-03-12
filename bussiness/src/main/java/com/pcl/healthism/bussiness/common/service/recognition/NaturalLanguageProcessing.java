package com.pcl.healthism.bussiness.common.service.recognition;

import java.util.ArrayList;
import java.util.Objects;
import java.util.concurrent.Future;
import java.util.stream.Collectors;
import java.util.stream.Stream;

public interface NaturalLanguageProcessing {
    class DependencyTreeNode {
        int id;
        String word;
        String postag;
        int parent;
        String dependencyRelation;
        ArrayList<Integer> children;

        DependencyTreeNode() { }

        public DependencyTreeNode(int id, String word, String postag, int parent, String dependencyRelation) {
            this.id = id;
            this.word = word;
            this.postag = postag;
            this.parent = parent;
            this.dependencyRelation = dependencyRelation;
        }

        public int getId() {
            return id;
        }

        public void setId(int id) {
            this.id = id;
        }

        public String getWord() {
            return word;
        }

        public void setWord(String word) {
            this.word = word;
        }

        public String getPostag() {
            return postag;
        }

        public void setPostag(String postag) {
            this.postag = postag;
        }

        public int getParent() {
            return parent;
        }

        public void setParent(int parent) {
            this.parent = parent;
        }

        public String getDependencyRelation() {
            return dependencyRelation;
        }

        public void setDependencyRelation(String dependencyRelation) {
            this.dependencyRelation = dependencyRelation;
        }

        public ArrayList<Integer> getChildren() {
            return children;
        }

        public void setChildren(ArrayList<Integer> children) {
            this.children = children;
        }

        @Override
        public String toString() {
            return String.format("(\n\tid=%d,\n\tword=%s,\n\tpostag=%s,\n\tparent=%d,\n\tdependencyRelation=%s,\n\tchildren=[%s]\n)",
                    id, word, postag, parent, dependencyRelation, children.stream().map(Objects::toString).collect(Collectors.joining(" ,")));
        }
    }

    class DependencyTree {
        private ArrayList<DependencyTreeNode> nodes = new ArrayList<>();

        public ArrayList<DependencyTreeNode> getNodes() {
            return nodes;
        }

        public void addNode() {
            DependencyTreeNode node = new DependencyTreeNode();
            node.id = nodes.size();
            node.parent = node.id;
            node.children = new ArrayList<>();
            nodes.add(node);
        }

        public void add(DependencyTreeNode node) {
            nodes.add(node);
        }

        public void postConstruct() {
            // 更新父子关系，父亲可能会在儿子之后被加入到树中，因此需要在整个树构建完成后再更新
            nodes.forEach(node -> node.children = new ArrayList<>());
            nodes.stream().filter(node -> node.id != nodes.get(node.parent).id)
                    .forEach(node -> nodes.get(node.parent).children.add(node.id));
        }

        public Stream<DependencyTreeNode> childrenStream(DependencyTreeNode root) {
            return root.children.stream().map(childId -> nodes.get(childId));
        }

        @Override
        public String toString() {
            return nodes.stream().map(Objects::toString).collect(Collectors.joining("\n"));
        }
    }

    Future<String> asyncErrorCorrection(String text);
    Future<DependencyTree> asyncDependencyParsing(String text);
}
