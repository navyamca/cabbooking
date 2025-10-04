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
public class NominatimGeocodingService {

    private final OkHttpClient client = new OkHttpClient.Builder()
            .callTimeout(Duration.ofSeconds(20))
            .build();

    public static class Coordinates {
        public double lat;
        public double lon;
        public Coordinates(double lat, double lon) { this.lat = lat; this.lon = lon; }
    }

    public Coordinates geocode(String address) throws Exception {
        String url = "https://nominatim.openstreetmap.org/search?q=" + URLEncoder.encode(address, StandardCharsets.UTF_8) + "&format=json&limit=1";

        Request request = new Request.Builder()
                .header("User-Agent", "JavaApp")
                .url(url)
                .build();

        try (Response response = client.newCall(request).execute()) {
            if (!response.isSuccessful()) throw new RuntimeException("Nominatim HTTP error: " + response.code());

            String body = response.body().string();
            JSONArray results = new JSONArray(body);
            if (results.length() == 0) throw new RuntimeException("Address not found: " + address);

            JSONObject first = results.getJSONObject(0);
            double lat = first.getDouble("lat");
            double lon = first.getDouble("lon");
            return new Coordinates(lat, lon);
        }
    }
}

