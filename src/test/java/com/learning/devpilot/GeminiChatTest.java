
package com.learning.devpilot;

import org.junit.jupiter.api.Test;
import org.springframework.ai.chat.model.ChatModel;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;

import static org.junit.jupiter.api.Assertions.*;

@SpringBootTest
class GeminiChatTest {

    @Autowired
    private ChatModel chatModel;

    @Test
    void shouldGenerateGeminiResponse() {

        String response = chatModel.call(
                "Explain what a REST API is in two sentences."
        );

        assertNotNull(response);
        assertFalse(response.isBlank());

        System.out.println("Gemini Response: " + response);
    }
}
