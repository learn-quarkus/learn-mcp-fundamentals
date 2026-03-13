package org.acme.raiseticket;

import java.util.logging.Logger;

import dev.langchain4j.agent.tool.Tool;
import dev.langchain4j.service.SystemMessage;
import io.quarkiverse.langchain4j.mcp.runtime.McpToolBox;
import jakarta.enterprise.context.ApplicationScoped;

@ApplicationScoped
public class RaiseJiraTicket {
    Logger logger = Logger.getLogger(RaiseJiraTicket.class.getName());

    @Tool("Raise a ticket for a customer issue")
    @McpToolBox("atlassian")
    @SystemMessage("""
            Use the MCP Server {atlassian} and the MCP jira_create_issue tool to raise a ticket for the customer issue with {issueDescription}
            with cloudId as jayachristina.atlassian.net,  projectKey 'KAN' and issueTypeName 'Task'. 
            Provide a concise summary of the issue in the ticket description.            
            """)
    public void raiseTicket(String customerId, String issueDescription) {
        // Implementation to raise a ticket for the customer issue
        logger.info("***************Raising ticket for customer: " + customerId);
    }

    @Tool("Get ticket details")
    public String getTicketDetails(String ticketId) {
        // Implementation to retrieve ticket details for the given ticketId
        logger.info("***************Retrieving details for ticket ID: " + ticketId);
        return "Details for ticket ID " + ticketId + ": [Sample Ticket Details]";
    }

    @Tool("List all tickets for a customer")
    public String listAllTickets(String customerId) {
        // Implementation to list all tickets for the given customerId
        logger.info("***************Listing all tickets for customer ID: " + customerId);
        return "List of all tickets for customer " + customerId + ": [Sample Ticket List]";
    }

}
