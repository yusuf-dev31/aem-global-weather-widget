package com.alviglobal.core.models;

import com.alviglobal.core.services.WeatherService;
import org.apache.sling.api.SlingHttpServletRequest;
import org.apache.sling.models.annotations.Default;
import org.apache.sling.models.annotations.Model;
import org.apache.sling.models.annotations.injectorspecific.OSGiService;
import org.apache.sling.models.annotations.injectorspecific.ValueMapValue;

@Model(adaptables = SlingHttpServletRequest.class)
public class WeatherModel {

    @ValueMapValue
    @Default(values = "London")
    private String city;

    @ValueMapValue
    @Default(values = "")
    private String country;

    @OSGiService
    private WeatherService weatherService;

    public String getCity() { return city; }

    public String getCountry() { return country; }


    public String getWeatherJson() {
        if (weatherService != null) {
            return weatherService.getWeather(city, country);
        }
        return "{}";
    }
}