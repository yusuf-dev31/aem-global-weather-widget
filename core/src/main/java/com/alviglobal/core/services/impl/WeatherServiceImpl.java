package com.alviglobal.core.services.impl;

import com.alviglobal.core.config.WeatherConfig;
import com.alviglobal.core.services.WeatherService;
import org.osgi.service.component.annotations.Activate;
import org.osgi.service.component.annotations.Component;
import org.osgi.service.metatype.annotations.Designate;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

import java.io.BufferedReader;
import java.io.InputStreamReader;
import java.net.HttpURLConnection;
import java.net.URL;
import java.net.URLEncoder;
import java.nio.charset.StandardCharsets;

@Component(service = WeatherService.class, immediate = true)
@Designate(ocd = WeatherConfig.class)
public class WeatherServiceImpl implements WeatherService {

    private static final Logger LOG = LoggerFactory.getLogger(WeatherServiceImpl.class);
    private String apiKey;
    private String apiUrl;

    @Activate
    protected void activate(final WeatherConfig config) {
        this.apiKey = config.apiKey();
        this.apiUrl = config.apiUrl();
    }

    @Override
    public String getWeather(String city, String country) {
        HttpURLConnection connection = null;
        try {
            // FIX: Query logic improved
            String query = city;
            if (country != null && !country.isEmpty()) {
                query = city + "," + country;
            }

            String urlString = String.format("%s?q=%s&appid=%s&units=metric",
                    apiUrl, URLEncoder.encode(query, StandardCharsets.UTF_8.name()), apiKey);

            URL url = new URL(urlString);
            connection = (HttpURLConnection) url.openConnection();
            connection.setRequestMethod("GET");
            connection.setConnectTimeout(5000);

            if (connection.getResponseCode() == 200) {
                BufferedReader reader = new BufferedReader(new InputStreamReader(connection.getInputStream(), StandardCharsets.UTF_8));
                StringBuilder response = new StringBuilder();
                String line;
                while ((line = reader.readLine()) != null) {
                    response.append(line);
                }
                reader.close();
                return response.toString();
            }
            return "{\"error\":\"City not found\"}";

        } catch (Exception e) {
            LOG.error("Weather API Exception", e);
            return "{\"error\":\"Server Error\"}";
        } finally {
            if (connection != null) connection.disconnect();
        }
    }
}