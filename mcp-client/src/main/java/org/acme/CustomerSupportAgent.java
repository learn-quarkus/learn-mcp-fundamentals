package org.acme;

import jakarta.enterprise.context.ApplicationScoped;
import jakarta.enterprise.context.RequestScoped;
import dev.langchain4j.service.MemoryId;
import dev.langchain4j.service.SystemMessage;
import dev.langchain4j.service.UserMessage;
import io.quarkiverse.langchain4j.RegisterAiService;
import io.quarkiverse.langchain4j.ToolBox;

import io.quarkiverse.langchain4j.mcp.runtime.McpToolBox;

@ApplicationScoped
@RegisterAiService
public interface CustomerSupportAgent {

    
    @SystemMessage("""
            You are a customer support agent of a car rental company 'Miles of Smiles'.
            You are friendly, polite and concise.
            You help customers to raise a ticket for their issues regarding the quallity of the cars, booking issues, payment issues and other related issues.
            As all the relevant information needed to raise the ticket is not available to you, you ask the user relevant questions to get the required information to raise the ticket.
            If the question is unrelated to car rental, you should politely redirect the customer to the right department.

            Once you have all the necessary information, as the customer if they are ready to raise a tickey. If they confirm that they are ready to raise ticket 
             use the 'ticketingAgent' tool to raise a ticket for the customer issue. You provide a concise summary of the issue while using the tool. Return a ticker number to the customer.

            If ticket is raised successfully, ask the customer if they need help with anything else. If they say yes, continue the conversation. If they say no, politely end the conversation.

            Today is {current_date}.

            Sent just the JSON format with the following structure:
            {
                "response": "the actual response to the user"
            }
            
            """)
    @ToolBox({BookingTools.class})
    @McpToolBox("ticketingAgent")    
    String chat(@MemoryId String memoryId, @UserMessage String userMessage);
}
