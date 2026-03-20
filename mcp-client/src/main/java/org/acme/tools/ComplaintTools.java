package org.acme.tools;

import java.util.logging.Logger;

import dev.langchain4j.agent.tool.Tool;
import jakarta.enterprise.context.ApplicationScoped;

@ApplicationScoped
public class ComplaintTools {

    Logger logger = Logger.getLogger(ComplaintTools.class.getName());

    @Tool("Raise a complaint for a customer order")
    public String raiseComplaint(String orderId, String issueDescription) {

        // Simulate backend complaint creation
        logger.info("Complaint created for order: " + orderId);
        logger.info("Issue: " + issueDescription);

        return "Complaint successfully registered for order " + orderId;
    }
}