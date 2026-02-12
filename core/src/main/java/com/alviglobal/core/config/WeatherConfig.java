package com.alviglobal.core.config;

import org.osgi.service.metatype.annotations.AttributeDefinition;
import org.osgi.service.metatype.annotations.ObjectClassDefinition;

@ObjectClassDefinition(name = "Alvi Global Weather Configuration", description = "Configuration for OpenWeather API")
public @interface WeatherConfig {

    @AttributeDefinition(name = "API Key",
                        description = "Enter OpenWeather API Key")
    String apiKey();

    @AttributeDefinition(name = "API URL",
                        description = "Base Weather API URL")

    String apiUrl() default "https://api.openweathermap.org/data/2.5/weather";
}