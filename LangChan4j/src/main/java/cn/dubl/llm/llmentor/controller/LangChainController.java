package cn.dubl.llm.llmentor.controller;

import cn.dubl.llm.llmentor.service.LangChainAiService;
import cn.dubl.llm.llmentor.service.LangChainMemoryAiService;
import cn.dubl.llm.llmentor.service.RedisChatMemoryStore;
import dev.langchain4j.memory.chat.MessageWindowChatMemory;
import dev.langchain4j.model.openai.OpenAiChatModel;
import dev.langchain4j.service.AiServices;
import jakarta.servlet.http.HttpServletResponse;
import org.springframework.beans.factory.InitializingBean;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.redis.core.RedisTemplate;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

/**
 * @author dubaolei
 * @version 1.0.0
 * @ClassName LangChainController.java
 * @Description TODO
 * @createTime 2026年03月16日 21:43:00
 */
@RestController
@RequestMapping("/langchain")
public class LangChainController implements InitializingBean {

    @Autowired
    OpenAiChatModel chatModel;

    @RequestMapping("/hello")
    public String hello() {
        return chatModel.chat("你好,你是谁？");
    }

    @Autowired
    private LangChainAiService aiService;

//    @RequestMapping("/chat")
//    public String chat(HttpServletResponse response) {
//        response.setCharacterEncoding("UTF-8");
//        return aiService.chat11("日本都有哪些美食？");
//    }

    private LangChainMemoryAiService langChainMemoryAiService;

    @RequestMapping("/memoryChat")
    public String memoryChat(HttpServletResponse response, String msg, String memoryId) {
        response.setCharacterEncoding("UTF-8");
        return langChainMemoryAiService.chatMemory(memoryId, msg);
    }

    @Autowired
    private RedisChatMemoryStore redisChatMemoryStore;
    @Override
    public void afterPropertiesSet() throws Exception {
        langChainMemoryAiService = AiServices.builder(LangChainMemoryAiService.class)
                .chatModel(chatModel)
                .chatMemoryProvider(memoryId -> MessageWindowChatMemory.builder().id(memoryId).maxMessages(10).chatMemoryStore(redisChatMemoryStore).build())
                .build();

    }
}
