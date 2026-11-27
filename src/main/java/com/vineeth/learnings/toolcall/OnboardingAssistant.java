package com.vineeth.learnings.toolcall;

import static dev.langchain4j.model.chat.Capability.RESPONSE_FORMAT_JSON_SCHEMA;

import com.vineeth.learnings.constants.OpenAIModelList;

import dev.langchain4j.model.chat.ChatModel;
import dev.langchain4j.model.openai.OpenAiChatModel;
import dev.langchain4j.service.AiServices;

public class OnboardingAssistant {

	public static void main(String[] args) {
		
		executeOnboardingAssistanceTools();
		
		
	}
	
	private static void executeOnboardingAssistanceTools() {
		
		String apiKey = System.getenv("OPENAI_API_KEY");
		
		//Model params
		ChatModel model = OpenAiChatModel.builder()
				.apiKey(apiKey)
				.modelName(OpenAIModelList.MiniModel)
				//.logRequests(true)
				//.logResponses(true)
				.build();
		
		//Object for the tools
		OnboardingServiceTools tools = new OnboardingServiceTools();
		
		//Creating object for the AiService
		OnboardingAiServices aiService = AiServices.builder(OnboardingAiServices.class)
												.chatModel(model)
												.tools(tools)
												.build();
		
		
		String query = "The candidate has 11 years of experience and got 9 score in interview, whats his poistion and workstation details?";
		String response = aiService.chatWithOnboardingAssistant(query);
		
		System.out.println("Query : "+query);
		System.out.println("Response : "+response);

	}

}
