package com.cityasist.api;

import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import java.util.Locale;
import java.util.Map;

@RestController
@RequestMapping("/api/v1/aqi")
public class AqiController {

    private record CityAqi(String city, int aqi, String category) {}

    // Simple in-memory demo data so each city shows different values
    private static final Map<String, CityAqi> DEMO_DATA = Map.of(
            "mumbai",    new CityAqi("Mumbai", 110, "Moderate"),
            "pune",      new CityAqi("Pune", 75, "Satisfactory"),
            "hyderabad", new CityAqi("Hyderabad", 130, "Moderate"),
            "delhi",     new CityAqi("Delhi", 180, "Poor"),
            "kolkata",   new CityAqi("Kolkata", 150, "Moderate")
    );

    @GetMapping("/city")
    public ResponseEntity<Map<String, Object>> getCityAqi(@RequestParam("name") String name) {
        String key = name == null ? "" : name.toLowerCase(Locale.ROOT).trim();
        CityAqi aqi = DEMO_DATA.getOrDefault(key, new CityAqi(name, 90, "Moderate"));

        return ResponseEntity.ok(Map.of(
                "city", aqi.city(),
                "aqi", aqi.aqi(),
                "category", aqi.category()
        ));
    }
}
