package com.DSL;

import com.DSL.dsl.DSLLoader;
import com.DSL.fsm.Context;
import com.DSL.fsm.Manager;
import com.DSL.fsm.State;
import com.DSL.fsm.handler.STATEHandler;
import com.DSL.nlu.IntentResult;
import com.DSL.nlu.LLMNLU;
import com.DSL.nlu.NLU;

import java.util.Map;
import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        // 初始化 Context
        Context context = new Context();

        // 加载DSL， 构建Handlers
        DSLLoader dslLoader = new DSLLoader();
        Map<State, STATEHandler> handlers = dslLoader.buildHandlers("src/main/java/com/DSL/dsl/agent_dsl.yml");

        // 构建Manager
        Manager manager = new Manager(handlers);
//        manager.printState();

        // 进行初始化
        manager.init(context);

        // 初始化NLU
        NLU nlu = new LLMNLU();

        // 命令行交互循环
        Scanner scanner = new Scanner(System.in);
        System.out.println("秘书Agent启动，输入exit退出");
        while (true) {
            System.out.println(">> ");
            String input = scanner.nextLine();

            if("exit".equalsIgnoreCase(input)){
                break;
            }

            // NLU进行解析
            IntentResult intent = nlu.parseIntent(input);
//            intent.printIntentResult();

            // FSM进行状态转移
            String response = manager.handle(intent, context);
//            manager.printState();

            // 输出结果
            if(response != null && !response.isEmpty()){
                System.out.println(response);
            }
        }
    }
}