package com.bookingCab.service;

import okhttp3.OkHttpClient;
import okhttp3.Request;
import okhttp3.Response;
import org.json.JSONArray;
import org.json.JSONObject;
import org.springframework.stereotype.Service;

import java.net.URLEncoder;
import java.nio.charset.StandardCharsets;
import java.time.Duration;

@Service
public class OsrmDistanceService {

    private final OkHttpClient client = new OkHttpClient.Builder()
            .callTimeout(Duration.ofSeconds(20))
            .build();

    public double[] getDistanceDuration(double originLat, double originLon, double destLat, double destLon) throws Exception {
        String coords = originLon + "," + originLat + ";" + destLon + "," + destLat; // lon,lat order
        String url = "https://router.project-osrm.org/route/v1/driving/" + URLEncoder.encode(coords, StandardCharsets.UTF_8) + "?overview=false";

        Request request = new Request.Builder().url(url).build();
        try (Response response = client.newCall(request).execute()) {
            if (!response.isSuccessful()) throw new RuntimeException("OSRM HTTP error: " + response.code());

            String body = response.body().string();
            JSONObject json = new JSONObject(body);

            if (!"Ok".equalsIgnoreCase(json.optString("code"))) {
                throw new RuntimeException("OSRM API error: " + json.optString("message", "unknown error"));
            }

            JSONArray routes = json.getJSONArray("routes");
            JSONObject route = routes.getJSONObject(0);

            double distanceKm = route.getDouble("distance") / 1000.0;
            double durationMinutes = route.getDouble("duration") / 60.0;

            return new double[]{distanceKm, durationMinutes};
        }
    }
}

