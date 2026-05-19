package cn.dubl.llm.llmentor.service;

import org.springframework.ai.chat.memory.ChatMemory;
import org.springframework.ai.chat.memory.MessageWindowChatMemory;
import org.springframework.ai.chat.memory.repository.jdbc.JdbcChatMemoryRepository;
import org.springframework.context.annotation.Bean;

/**
 * @author dubaolei
 * @version 1.0.0
 * @ClassName JdbcChatMemoryConfiguration.java
 * @Description TODO
 * @createTime 2026年03月15日 18:34:00
 */
//public class JdbcChatMemoryConfiguration {
//    @Bean
//    ChatMemory chatMemory(JdbcChatMemoryRepository chatMemoryRepository) {
//        return MessageWindowChatMemory.builder().chatMemoryRepository(chatMemoryRepository).build();
//    }
//}
