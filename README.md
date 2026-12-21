# Java AI 示例

基于 Java 17、Maven 和 Spring Boot 的 LangChain4j 与 Spring AI 示例。

## 模块

- `langchain4j` 使用 LangChain4j，包含普通聊天、流式聊天和场景示例。
- `spring-ai` 使用 Spring AI，包含 ChatClient 和场景示例。

## 启动

使用 JDK 17 或更高版本和 Maven。先在对应模块的 `src/main/resources/application.yaml` 中配置可用的模型地址、模型名称和凭据。也可以使用 Spring Boot 外部配置覆盖这些设置。

在项目根目录运行

```bash
mvn -pl langchain4j org.springframework.boot:spring-boot-maven-plugin:3.5.16:run
mvn -pl spring-ai org.springframework.boot:spring-boot-maven-plugin:3.5.16:run
```

两个命令分别启动对应模块。默认 LangChain4j 使用 8888 端口，Spring AI 使用 8080 端口。以下示例以 LangChain4j 为例，调用 Spring AI 时将端口换为 8080。

## 场景示例

### 对话与提示词工程

通过受众变量调整解释风格。

```bash
curl -X POST http://localhost:8888/scenarios/prompt \
  -H 'Content-Type: application/json' \
  -d '{"audience":"Java 初学者","question":"解释什么是线程池"}'
```

### 结构化输出

将自然语言订单转换为包含 `product`、`quantity`、`deliveryCity` 的 JSON 对象。模型生成的字段可能需要业务校验。

```bash
curl -X POST http://localhost:8888/scenarios/extract \
  -H 'Content-Type: application/json' \
  -d '{"message":"订购 3 本 Java 入门书，送到上海"}'
```

### 会话记忆

使用相同的 sessionId 连续提问，使用不同的 sessionId 隔离历史。示例保留最近最多 20 条消息，数据保存在进程内存中，重启后清空。

```bash
curl -X POST http://localhost:8888/scenarios/memory/demo-001 \
  -H 'Content-Type: application/json' \
  -d '{"message":"我正在学习 Java，已经了解集合。"}'

curl -X POST http://localhost:8888/scenarios/memory/demo-001 \
  -H 'Content-Type: application/json' \
  -d '{"message":"我之前说正在学习什么？"}'
```

### Function Call / 工具调用

模型可调用本地 `stock` 方法查询示例库存。商品编号 BK001 和 BK002 分别对应两本示例书。需要选择支持工具调用的模型和服务端。

```bash
curl -X POST http://localhost:8888/scenarios/tools \
  -H 'Content-Type: application/json' \
  -d '{"message":"BK001 还有多少库存？"}'
```

场景代码分别位于两个模块的 `scenario` 包。工具查询使用固定示例数据，实际应用可接入业务系统。
