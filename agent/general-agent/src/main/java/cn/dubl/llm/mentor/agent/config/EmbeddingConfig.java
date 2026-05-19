package cn.dubl.llm.mentor.agent.config;

import dev.langchain4j.model.embedding.BgeSmallZhEmbeddingModel;
import dev.langchain4j.model.embedding.EmbeddingModel;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

/**
 * @author dubaolei
 * @version 1.0.0
 * @ClassName EmbeddingConfig.java
 * @Description TODO
 * @createTime 2026年05月07日 20:41:00
 */
@Configuration
public class EmbeddingConfig {

    @Bean
    public EmbeddingModel embeddingModel() {
        // 直接加载Java版BGE中文向量模型（本地离线）
        return new BgeSmallZhEmbeddingModel();
    }
}