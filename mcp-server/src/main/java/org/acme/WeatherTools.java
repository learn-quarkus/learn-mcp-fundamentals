package org.acme;

import java.util.logging.Logger;

import dev.langchain4j.agent.tool.Tool;
import jakarta.enterprise.context.ApplicationScoped;

@ApplicationScoped
public class WeatherTools {
    Logger logger = Logger.getLogger(WeatherTools.class.getName());

    @Tool("Weather forecast for a city")
    public String getWeatherForecastForCity(String city) {
        // Implementation to cancel the booking with the given bookingId
        logger.info("***************Weather enquiry for: " + city); 
        return "The weather forecast for " + city + " is: [Sample Weather Forecast]";
    }

}
