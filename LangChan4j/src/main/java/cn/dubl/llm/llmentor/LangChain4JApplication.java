package cn.dubl.llm.llmentor;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.context.ConfigurableApplicationContext;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

@SpringBootApplication
public class LangChain4JApplication {

	private static final Logger log = LoggerFactory.getLogger(LangChain4JApplication.class);

	public static void main(String[] args) {
		ConfigurableApplicationContext context = SpringApplication.run(LangChain4JApplication.class, args);

	}

}
