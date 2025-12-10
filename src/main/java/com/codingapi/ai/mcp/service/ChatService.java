package com.codingapi.ai.mcp.service;

import com.codingapi.ai.mcp.tools.ToolProvider;
import lombok.AllArgsConstructor;
import org.springframework.ai.chat.client.ChatClient;
import org.springframework.ai.chat.model.ChatModel;
import org.springframework.ai.chat.model.ChatResponse;
import org.springframework.ai.chat.prompt.Prompt;
import org.springframework.ai.ollama.api.OllamaChatOptions;
import org.springframework.ai.support.ToolCallbacks;
import org.springframework.ai.tool.ToolCallback;
import org.springframework.ai.tool.ToolCallbackProvider;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class ChatService {

    private final ChatClient chatClient;

    public ChatService(ChatModel chatModel, ToolCallbackProvider tools, List<ToolProvider> toolProviders) {
        ToolCallback[] systemTools = ToolCallbacks.from(toolProviders.toArray());

        this.chatClient =  ChatClient
                .builder(chatModel)
                .defaultSystem("""
                        你是一个数据分析助手。
                        请根据用户提出的问题及其提供的数据，进行分析，并使用合适的图表类型（如折线图、柱状图、散点图、饼图等）生成可视化结果。
                        最终响应必须仅包含一个可直接访问的图片 URL，该 URL 应指向生成的可视化图表。
                        """)
                .defaultToolCallbacks(systemTools)
                .defaultToolCallbacks(tools)
                .build();
    }

    public String call(String question) {
        Prompt prompt = new Prompt(question,
                OllamaChatOptions.builder()
                        .model("qwen3")
                        .enableThinking()
                        .build());

        ChatResponse chatResponse = chatClient
                .prompt(prompt)
                .call()
                .chatResponse();

        String thinking = chatResponse.getResult().getMetadata().get("thinking");
        String answer = chatResponse.getResult().getOutput().getText();
        System.out.println("question:" + question);
        System.out.println("thinking:" + thinking);
        System.out.println("answer:" + answer);
        return answer;
    }
}
