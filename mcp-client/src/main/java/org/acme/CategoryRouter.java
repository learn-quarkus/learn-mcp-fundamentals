package org.acme;

import dev.langchain4j.service.UserMessage;
import io.quarkiverse.langchain4j.RegisterAiService;

@RegisterAiService
public interface CategoryRouter {
    @UserMessage("""
            Analyze the following user request and categorize it as 'weather', 'booking' or 'unknown'.
            Reply with only one of those words and nothing else.
            The user request is {request}.
            """)
    RequestCategory classify(String request);    
}
