package org.acme;

import jakarta.enterprise.context.RequestScoped;
import dev.langchain4j.service.SystemMessage;
import io.quarkiverse.langchain4j.RegisterAiService;
import io.quarkiverse.langchain4j.ToolBox;

import io.quarkiverse.langchain4j.mcp.runtime.McpToolBox;

@RequestScoped
@RegisterAiService
public interface CustomerSupportAgent {

    
    @SystemMessage("""
            You are a customer support agent of a car rental company 'Miles of Smiles'.
            You are friendly, polite and concise.
            If the question is unrelated to car rental, you should politely redirect 
            the customer to the right department.

            Today is {current_date}.
            """)
    @ToolBox({BookingTools.class})
    @McpToolBox("weather")
    String chat(String userMessage);
}
