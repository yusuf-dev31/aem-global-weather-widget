package com.alviglobal.core.servlets;

import com.alviglobal.core.services.WeatherService;
import org.apache.sling.api.SlingHttpServletRequest;
import org.apache.sling.api.SlingHttpServletResponse;
import org.apache.sling.api.servlets.SlingSafeMethodsServlet;
import org.apache.sling.servlets.annotations.SlingServletPaths;
import org.osgi.service.component.annotations.Component;
import org.osgi.service.component.annotations.Reference;

import javax.servlet.Servlet;
import java.io.IOException;

@Component(service = Servlet.class)
@SlingServletPaths("/bin/alvi/weather")
public class WeatherServlet extends SlingSafeMethodsServlet {

    @Reference
    private WeatherService weatherService;

    @Override
    protected void doGet(SlingHttpServletRequest request, SlingHttpServletResponse response) throws IOException {
        String city = request.getParameter("city");
        String country = request.getParameter("country");

        response.setContentType("application/json");
        response.setCharacterEncoding("UTF-8");

        if (city == null || city.isEmpty()) {
            response.getWriter().write("{\"error\":\"City name is required\"}");
            return;
        }

        String json = weatherService.getWeather(city, country);
        response.getWriter().write(json);
    }
}