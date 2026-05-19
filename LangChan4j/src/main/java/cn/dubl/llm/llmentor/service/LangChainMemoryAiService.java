package cn.dubl.llm.llmentor.service;

import dev.langchain4j.service.MemoryId;
import dev.langchain4j.service.UserMessage;
import dev.langchain4j.service.spring.AiService;

/**
 * @author dubaolei
 * @version 1.0.0
 * @ClassName LangChainMemoryAiService.java
 * @Description TODO
 * @createTime 2026年03月22日 15:36:00
 */
@AiService
public interface LangChainMemoryAiService {

    String chatMemory(@MemoryId String memoryId, @UserMessage String userMessage);
}