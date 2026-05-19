package cn.dubl.llm.llmentor.service;

import org.springframework.stereotype.Service;

@Service
public class DemoService {

    public String getMessage() {
        return "Hello from DemoService! 依赖注入成功了！";
    }

    public String process(String input) {
        return "Processed: " + input;
    }
}
