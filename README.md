# DSL Agent - 智能秘书对话系统

基于DSL（领域特定语言）配置化的智能对话Agent，采用FSM状态机架构，支持自然语言意图识别和多种业务场景。

## 项目架构

```
├── dsl/        # DSL解析模块 - YAML配置驱动
├── fsm/        # 有限状态机 - 状态流转控制
├── nlu/        # 自然语言理解 - LLM意图识别
├── service/    # 业务服务 - 天气/新闻等
└── util/       # 工具类 - 爬虫/HTTP客户端等
```

## 核心特性

- **配置化架构**：通过YAML DSL文件定义意图-动作-参数，业务扩展零代码
- **状态机管理**：INIT → IDLE → 业务状态 → IDLE 的完整生命周期
- **LLM意图识别**：集成大模型实现自然语言理解
- **服务可插拔**：天气API、新闻爬虫等服务的统一抽象

## 快速开始

### 环境要求
- Java 21+
- Maven

### 运行
```bash
mvn compile exec:java -Dexec.mainClass="com.DSL.Main"
```

### DSL配置示例
```yaml
# agent_dsl.yml
- intent: ASK_WEATHER
  action: FETCH_WEATHER
  default_params:
    city: 天津
    date: 昨天
```

## 技术栈

| 模块 | 技术 |
|------|------|
| DSL解析 | Jackson + 自定义解析器 |
| 网络请求 | HttpURLConnection |
| 网页爬虫 | Jsoup |
| 测试 | JUnit 4 |

## 项目统计

- 核心代码：~1500行
- 模块数：4个
- 测试类：10个
