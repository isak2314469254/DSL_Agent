package com.DSL.nlu;

// 接口，用于把文本解析成 IntentResult
public interface NLU {
    IntentResult parseIntent(String userInput);
}
