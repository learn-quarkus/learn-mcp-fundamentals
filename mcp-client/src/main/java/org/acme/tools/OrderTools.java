package org.acme.tools;

import java.util.logging.Logger;

import dev.langchain4j.agent.tool.Tool;
import jakarta.enterprise.context.ApplicationScoped;

@ApplicationScoped
public class OrderTools {
    Logger logger = Logger.getLogger(OrderTools.class.getName());

    @Tool("Cancel an order")

    public void cancelOrder(String orderId, String username) {
        // Implementation to cancel the order with the given orderId
        logger.info("***************Cancelled order with ID: " + orderId + " for user: " + username);
    }

    @Tool("Get order details")
    public String getOrderDetails(String orderId, String username) {
        // Implementation to retrieve order details for the given orderId
        logger.info("***************Retrieving details for order ID: " + orderId + " for user: " + username);
        return "Details for order ID " + orderId + " for user " + username + ": [Sample Order Details]"; 
    }

    @Tool("List all orders")
    public String listAllOrders(String username) {
        // Implementation to list all orders for a specific user
        logger.info("***************Listing all orders" + " for user: " + username);
        return "List of all orders for " + username + ": [Sample Order List]";
    }

}
