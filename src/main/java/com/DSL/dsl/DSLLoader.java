package com.DSL.dsl;

import com.DSL.fsm.State;
import com.DSL.fsm.handler.STATEHandler;
import com.DSL.util.DSLParseValue;
import com.DSL.util.DSLMap;

import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Paths;
import java.util.HashMap;
import java.util.List;
import java.util.Map;


public class DSLLoader {


    /**
     * 根据DSL文件构建handler表以及默认参数
     * @param filePath
     * @return
     * @throws IOException
     */
    public Map<State, STATEHandler> buildHandlers(String filePath){
        Map<State, STATEHandler> handlers = new HashMap<>();
        DSLMap DSLMap = new DSLMap();

        // todo load抛出的异常未进行初始化处理
        DSLConfig config = load(filePath);

        for (DSLRule rule : config.getRules()){
            STATEHandler handler = DSLMap.createHandlerForAction(rule.getAction(),rule.getDefaultParams());
            State state = DSLMap.valueOf(rule.getAction());
            handlers.put(state,handler);
        }
        return handlers;
    }

    /**
     * 读取 DSL 文件，并解析为 DSLConfig 对象
     * @param filePath
     * @return
     * @throws IOException
     */
    public DSLConfig load(String filePath) {
        DSLConfig config = new DSLConfig();
        DSLParseValue dslParseValue = new DSLParseValue();
        try {
            List<String> lines = Files.readAllLines(Paths.get(filePath));

            DSLRule currentRule = null;
            String currentIntent = null;
            boolean inDefaultParams = false;

            for (String rawLine : lines) {
                String line = rawLine.trim();

                // 跳过空行和注释
                if (line.isEmpty() || line.startsWith("#")) {
                    continue;
                }

                // 新规则开始
                if (line.startsWith("- intent:")) {
                    // 上一个 rule 先收尾
                    if (currentRule != null && currentIntent != null) {
                        config.addRule(currentIntent, currentRule);
                    }

                    currentIntent = dslParseValue.parseValue(line);
                    currentRule = new DSLRule();
                    inDefaultParams = false;
                    continue;
                }
                // action
                if (line.startsWith("action:")) {
                    currentRule.setAction(dslParseValue.parseValue(line));
                }
                // default_params 块开始
                else if (line.startsWith("default_params:")) {
                    inDefaultParams = true;
                }
                // default 参数
                else if (inDefaultParams && line.contains(":")) {
                    String key = dslParseValue.parseKey(line);
                    String value = dslParseValue.parseValue(line);
                    currentRule.addDefaultParam(key, value);
                }
            }

            // 最后一个 rule 收尾
            if (currentRule != null && currentIntent != null) {
                config.addRule(currentIntent, currentRule);
            }

            return config;
        }
        catch (IOException e) {
            throw new DSLLoadException("加载DSL文件失败"+filePath,e);
        }


    }
}
