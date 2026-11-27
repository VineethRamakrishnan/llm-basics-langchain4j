package com.vineeth.learnings.toolcall;

import dev.langchain4j.agent.tool.Tool;

/**
 * It has the tools which are related to the onboarding of the new-joinee
 * @author Vineeth
 *
 */
public class OnboardingServiceTools {

	/**
	 * This is company specific policy, before answering the user query, LLM should adhere to
	 * @param position
	 * @return
	 */
	@Tool("Getting the workstation details based on their designation")
	public String getWorkstationDetails(String position) {
		
		if(position.equalsIgnoreCase("Manager")) {
			return "HP laptop";
		}
		else if(position.equalsIgnoreCase("Tester")) {
			return "Dell laptop";
		}
		else if(position.equalsIgnoreCase("Developer")) {
			return "Macbook";			
		}
		
		
		return "Desktop";
	}
	
	/**
	 * Based on certain params, designating their position
	 * @param experienceYears
	 * @param interviewScore
	 * @return
	 */
	@Tool("Getting the position based on their interview performance and their experience years")
	public String getPositionDetailsBasedOnInterviewPerformance(int experienceYears, int interviewScore) {
		
		if(experienceYears > 10) {
			return "Manager";
		}
		else if(experienceYears > 5 && interviewScore >7) {
			return "Developer";
		}
		else if((experienceYears > 3) || (5 < interviewScore && interviewScore < 7)) {
			return "Tester";
		}
		
		return "Fresher";
	}
}
