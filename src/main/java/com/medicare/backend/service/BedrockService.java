package com.medicare.backend.service;

import org.springframework.stereotype.Service;

import software.amazon.awssdk.regions.Region;
import software.amazon.awssdk.services.bedrockruntime.BedrockRuntimeClient;
import software.amazon.awssdk.services.bedrockruntime.model.ConverseRequest;
import software.amazon.awssdk.services.bedrockruntime.model.ConverseResponse;
import software.amazon.awssdk.services.bedrockruntime.model.Message;
import software.amazon.awssdk.services.bedrockruntime.model.ContentBlock;
import software.amazon.awssdk.services.bedrockruntime.model.ConversationRole;

@Service
public class BedrockService {

    private final BedrockRuntimeClient bedrockClient;

    public BedrockService() {
        this.bedrockClient = BedrockRuntimeClient.builder()
                .region(Region.US_EAST_1)
                .build();
    }

    public String askAI(String question) {

        Message userMessage = Message.builder()
                .role(ConversationRole.USER)
                .content(ContentBlock.fromText(question))
                .build();

        ConverseRequest request = ConverseRequest.builder()
                .modelId("us.amazon.nova-lite-v1:0")
                .messages(userMessage)
                .inferenceConfig(config -> config
                        .maxTokens(300)
                        .temperature(0.5f))
                .build();

        ConverseResponse response = bedrockClient.converse(request);

        return response.output()
                .message()
                .content()
                .get(0)
                .text();
    }
}
