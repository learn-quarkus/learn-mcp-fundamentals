package org.acme;

import jakarta.enterprise.context.ApplicationScoped;
import org.acme.tools.ComplaintTools;
import org.acme.tools.OrderTools;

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
                Use the atlassian tool box to raise tickets    
                Once you have all the necessary information, 
                Use the 'atlassian' createJiraIssue MCP tool to create a new Jira issue in project 'KAN', cloudId as jayachristina.atlassian.net, Set the type to 'Bug'. Send description and summary based on the customer conversation.
                If ticket is raised successfully, return the ticket number from the MCP Server response and inform the customer about the successful ticket creation along with the ticket number. 

                After addressing the customer's issue, ask the customer if they need help with anything else. If they say yes, continue the conversation. 
                If they say no, politely end the conversation.
            
                The return should be strictly of the JSON format with the following structure and nothing else. No markdowns just the JSON response in plain text:
                {
                    "response": "the actual response to the user"
                }
                    """)
    @McpToolBox("atlassian")
    String chat(@MemoryId String memoryId, @UserMessage String userMessage, String username);
}
