package com.vineeth.learnings.toolcall;

import com.vineeth.learnings.model.Profile;

import dev.langchain4j.service.SystemMessage;
import dev.langchain4j.service.UserMessage;

public interface OnboardingAiServices {

	@SystemMessage("""
			You're helpful recruiting assistant.
			Use available tools to answer the position and their workstation details questions.
			Do not invent position or workstation details
			""")
	@UserMessage("{{it}}")						//default parameter placeholder
	String chatWithOnboardingAssistant(String inputQuery); 
}
