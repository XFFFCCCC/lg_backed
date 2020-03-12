package com.pcl.healthism.bussiness.common.service.recognition.impl;

import com.baidu.aip.nlp.AipNlp;
import com.google.gson.JsonArray;
import com.google.gson.JsonObject;
import com.google.gson.JsonParser;
import com.pcl.healthism.bussiness.common.service.recognition.NaturalLanguageProcessing;
import org.json.JSONObject;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.stereotype.Service;

import javax.annotation.PostConstruct;
import java.util.HashMap;
import java.util.concurrent.ExecutionException;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;
import java.util.concurrent.Future;

@Service
public class BaiduNaturalLanguageProcessing implements NaturalLanguageProcessing {
    //设置APPID/AK/SK
    private static final String APP_ID = "16932075";
    private static final String API_KEY = "xLEKcf9NDuj6N0QyGuRR0fKo";
    private static final String SECRET_KEY = "ED1KxrDu7SwTnvvwS5itFhNGV07y6yx2";

    private final static Logger Logger = LoggerFactory.getLogger(BaiduNaturalLanguageProcessing.class);

    private ExecutorService executorService = Executors.newFixedThreadPool(1);

    private AipNlp aipNlp;
    private static HashMap<String, Object> errorCorrectionOptions = new HashMap<>();
    private static HashMap<String, Object> depParserOptions = new HashMap<>();
    private JsonParser jsonParser = new JsonParser();

    @PostConstruct
    private void init() {
        aipNlp = new AipNlp(APP_ID, API_KEY, SECRET_KEY);
        // 可选：设置网络连接参数
        aipNlp.setConnectionTimeoutInMillis(2000);
        aipNlp.setSocketTimeoutInMillis(60000);
    }

    interface GetJsonObjectTask {
        JsonObject run() throws ExecutionException;
    }

    private JsonObject getJsonObjectWithTries(GetJsonObjectTask t) {
        int maxRetries = 3;
        int count = 0;
        while (true) {
            try {
                return t.run();
            }
            catch (ExecutionException e) {
                e.printStackTrace();
                if (++count >= maxRetries)
                    return null;
            }
        }
    }

    private JsonObject depParser(String text) {
        JSONObject result = aipNlp.depParser(text, depParserOptions);
        return jsonParser.parse(result.toString()).getAsJsonObject();
    }

    private JsonObject errorCorrection(String text) {
        JSONObject result = aipNlp.ecnet(text, errorCorrectionOptions);
        return jsonParser.parse(result.toString()).getAsJsonObject();
    }

    @Override
    public Future<String> asyncErrorCorrection(String text) {
        JsonObject correctionResult = getJsonObjectWithTries(() -> errorCorrection(text));
        if (correctionResult == null) return executorService.submit(() -> text);

        String result = correctionResult.get("item").getAsJsonObject().get("correct_query").getAsString();
        return executorService.submit(() -> result);
    }

    @Override
    public Future<DependencyTree> asyncDependencyParsing(String text) {
        DependencyTree dependencyTree = new DependencyTree();

        JsonObject dependency = getJsonObjectWithTries(() -> depParser(text));
        if (dependency != null && dependency.has("error_code")) dependency = null;

        dependencyTree.addNode();
        if (dependency == null) {
            return executorService.submit(() -> dependencyTree);
        }

        JsonArray words = dependency.get("items").getAsJsonArray();
        words.forEach(word -> dependencyTree.add(nodeFrom(word.getAsJsonObject())));
        dependencyTree.postConstruct();

        return executorService.submit(() -> dependencyTree);
    }


    private DependencyTreeNode nodeFrom(JsonObject wordObject) {
        int id = wordObject.get("id").getAsInt();
        String word = wordObject.get("word").getAsString();
        String postag = wordObject.get("postag").getAsString();
        int parent = wordObject.get("head").getAsInt();
        String dependencyRelation = wordObject.get("deprel").getAsString();

        return new DependencyTreeNode(id, word, postag, parent, dependencyRelation);
    }
}
