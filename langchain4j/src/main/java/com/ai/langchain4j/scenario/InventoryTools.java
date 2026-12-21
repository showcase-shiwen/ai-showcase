package com.ai.langchain4j.scenario;

import dev.langchain4j.agent.tool.P;
import dev.langchain4j.agent.tool.Tool;

/** 供模型调用的本地库存示例，数据固定在代码中。 */
public class InventoryTools {
    /**
     * {@code @Tool} 将方法注册为可调用工具，{@code @P} 描述参数供模型选择和填写。
     * @param sku 商品编号，匹配时忽略大小写
     * @return 商品库存信息或未找到提示
     */
    @Tool("查询示例商品库存，参数为商品编号，如 BK001")
    public String stock(@P("商品编号") String sku) {
        return switch (sku.toUpperCase(java.util.Locale.ROOT)) {
            case "BK001" -> "BK001：Java 入门书，库存 12 本";
            case "BK002" -> "BK002：AI 开发书，库存 5 本";
            default -> "未找到商品编号：" + sku;
        };
    }
}
