package com.ai.spring.scenario;

import org.springframework.ai.tool.annotation.Tool;
import org.springframework.ai.tool.annotation.ToolParam;

/** 供 ChatClient 使用的本地库存示例，数据固定在代码中。 */
public class InventoryTools {
    /**
     * {@code @Tool} 声明可调用方法，{@code @ToolParam} 为模型提供参数说明。
     * @param sku 商品编号，匹配时忽略大小写
     * @return 商品库存信息或未找到提示
     */
    @Tool(description = "查询示例商品库存，参数为商品编号，如 BK001")
    public String stock(@ToolParam(description = "商品编号") String sku) {
        return switch (sku.toUpperCase(java.util.Locale.ROOT)) {
            case "BK001" -> "BK001：Java 入门书，库存 12 本";
            case "BK002" -> "BK002：AI 开发书，库存 5 本";
            default -> "未找到商品编号：" + sku;
        };
    }
}
