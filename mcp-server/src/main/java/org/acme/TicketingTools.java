package org.acme;

import java.util.logging.Logger;

import dev.langchain4j.agent.tool.Tool;
import jakarta.enterprise.context.ApplicationScoped;

@ApplicationScoped
public class TicketingTools {
    Logger logger = Logger.getLogger(TicketingTools.class.getName());

    @Tool("Submit a ticket for a customer issue")
    public String submitTicket(String issueDescription) {
         // Implementation to submit the ticket with the given issue description
         logger.info("***************Submitting ticket for issue: " + issueDescription); 
         return "Ticket submitted successfully for the issue with ticket number xyz-1010101";
    }

}
