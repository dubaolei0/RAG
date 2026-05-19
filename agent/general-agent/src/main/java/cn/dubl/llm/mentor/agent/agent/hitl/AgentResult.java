package cn.dubl.llm.mentor.agent.agent.hitl;

public sealed interface AgentResult permits AgentFinished, AgentInterrupted {
}
