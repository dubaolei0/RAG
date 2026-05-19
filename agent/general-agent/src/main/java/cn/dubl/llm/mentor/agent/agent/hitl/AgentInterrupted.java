package cn.dubl.llm.mentor.agent.agent.hitl;

import org.springframework.ai.chat.messages.Message;

import java.util.List;
import java.util.Map;

public record AgentInterrupted(List<PendingToolCall> pendingToolCalls,
                               List<Message> checkpointMessages,
                               Map<String, Object> context) implements AgentResult {
}
