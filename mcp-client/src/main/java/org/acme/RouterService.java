package org.acme;

import io.quarkus.logging.Log;
import jakarta.enterprise.context.RequestScoped;

import java.util.function.UnaryOperator;

@RequestScoped
public class RouterService {

    private final CategoryRouter categoryRouter;

    private final CustomerSupportAgent customerSupportAgent;

    public RouterService(CategoryRouter categoryRouter,CustomerSupportAgent customerSupportAgent) {
        this.categoryRouter = categoryRouter;
        this.customerSupportAgent = customerSupportAgent;
    }

    public UnaryOperator<String> findExpert(String request) {
        RequestCategory requestCategory = categoryRouter.classify(request);
        Log.infof("Detected request category: %s", requestCategory);
        return switch (requestCategory) {
            case BOOKING -> customerSupportAgent::chat;
            default -> ignore -> "I cannot find an appropriate category for this request.";
        };
    }
}