package com.coworking.service;

import com.fasterxml.jackson.databind.JsonNode;
import com.fasterxml.jackson.databind.ObjectMapper;
import okhttp3.OkHttpClient;
import okhttp3.Request;
import okhttp3.Response;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.stereotype.Service;
import java.io.IOException;
import java.math.BigDecimal;
import java.math.RoundingMode;

@Service
public class CurrencyService {

    private static final Logger log = LoggerFactory.getLogger(CurrencyService.class);
    private final OkHttpClient client = new OkHttpClient();
    private final ObjectMapper mapper = new ObjectMapper();


    private static final String API_URL = "https://open.er-api.com/v6/latest/RUB";

    public BigDecimal getUsdRate() {
        try {
            Request request = new Request.Builder()
                    .url(API_URL)
                    .get()
                    .build();

            try (Response response = client.newCall(request).execute()) {
                if (!response.isSuccessful()) {
                    log.error("Ошибка API: {}", response.code());
                    return BigDecimal.valueOf(0.01); // запасной курс
                }

                String json = response.body().string();
                JsonNode root = mapper.readTree(json);
                double usdRate = root.path("rates").path("USD").asDouble();

                log.info("Курс USD: {}", usdRate);
                return BigDecimal.valueOf(usdRate).setScale(4, RoundingMode.HALF_UP);
            }
        } catch (IOException e) {
            log.error("Ошибка получения курса валют: {}", e.getMessage());
            return BigDecimal.valueOf(0.01);
        }
    }

    public BigDecimal convertRubToUsd(BigDecimal rub) {
        if (rub == null) return BigDecimal.ZERO;
        BigDecimal rate = getUsdRate();
        if (rate.compareTo(BigDecimal.ZERO) == 0) return BigDecimal.ZERO;
        return rub.multiply(rate).setScale(2, RoundingMode.HALF_UP);
    }
}