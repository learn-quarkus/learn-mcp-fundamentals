package org.acme;

import java.util.logging.Logger;

import dev.langchain4j.agent.tool.Tool;
import dev.langchain4j.service.SystemMessage;
import io.quarkiverse.langchain4j.mcp.runtime.McpToolBox;
import jakarta.enterprise.context.ApplicationScoped;

@ApplicationScoped
public class TicketingTools {
    Logger logger = Logger.getLogger(TicketingTools.class.getName());
    @SystemMessage("""
            Use the  createJiraIssue tool to raise a ticket for the customer issue with {issueDescription}
            with cloudId as jayachristina.atlassian.net,  projectKey 'KAN' and issueTypeName 'Task'. 
            Provide a concise summary of the issue in the ticket description.            
            """)
    @Tool("Submit a ticket for a customer issue")
    @McpToolBox("atlassian")
    public String submitTicket(String issueDescription) {
         // Implementation to submit the ticket with the given issue description
         logger.info("***************Submitting ticket for issue: " + issueDescription); 
         return "Ticket submitted successfully for the issue with ticket number xyz-1010101";
    }

}


