package com.vineeth.learnings.toolcall;

import com.vineeth.learnings.constants.OpenAIModelList;

import dev.langchain4j.model.chat.ChatModel;
import dev.langchain4j.model.openai.OpenAiChatModel;
import dev.langchain4j.service.AiServices;

/**
 * Toolcalling is very important component in the AI powered application, 
 * it turns our application into our organization goals specific
 * 
 * @author Vineeth
 *
 */
public class OnboardingAssistant {

	public static void main(String[] args) {
		
		//Based on the registered tools, its answering the user query with requesting necessary toolcalling invocations
		executeOnboardingAssistanceTools();
		
	}
	
	/**
	 * This tool helps to onboard the employees
	 * 	- decides the employment eligibility based on interview score
	 *  - decides the workstation need to be  for them
	 */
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
