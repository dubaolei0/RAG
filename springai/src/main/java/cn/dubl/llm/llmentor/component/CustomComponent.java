package cn.dubl.llm.llmentor.component;

import org.springframework.stereotype.Component;

/**
 * 示例 Component，演示 @Component 注解的使用
 */
@Component
public class CustomComponent {

    public String doSomething() {
        return "CustomComponent 被调用了！";
    }
}
