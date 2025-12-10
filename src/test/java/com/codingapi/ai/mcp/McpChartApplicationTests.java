package com.codingapi.ai.mcp;

import com.codingapi.ai.mcp.service.ChatService;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;

@SpringBootTest
class McpChartApplicationTests {

    @Autowired
    private ChatService chatService;

    @Test
    void call() {
        String question = """
                查询一年级1班的同学性别分布信息，并根据性别绘制饼状图出来。
                """;
        chatService.call(question);
    }

}
