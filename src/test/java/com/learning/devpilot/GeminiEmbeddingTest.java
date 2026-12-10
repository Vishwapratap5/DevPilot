package com.learning.devpilot;

import org.junit.jupiter.api.Test;
import org.springframework.ai.embedding.EmbeddingModel;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;

import static org.junit.jupiter.api.Assertions.*;

@SpringBootTest
class GeminiEmbeddingTest {

    @Autowired
    private EmbeddingModel embeddingModel;

    @Test
    void shouldGenerateGeminiEmbedding() {

        float[] embedding = embeddingModel.embed(
                "DevPilot is an AI-powered codebase assistant."
        );

        assertNotNull(embedding);
        assertEquals(768, embedding.length);

        System.out.println("Embedding dimensions: " + embedding.length);
        System.out.println("First embedding value: " + embedding[0]);
    }
}