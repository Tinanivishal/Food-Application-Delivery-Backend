package com.food.foodapp.service;

import org.apache.http.client.methods.CloseableHttpResponse;
import org.apache.http.client.methods.HttpPost;
import org.apache.http.entity.StringEntity;
import org.apache.http.impl.client.CloseableHttpClient;
import org.apache.http.impl.client.HttpClients;
import org.apache.http.util.EntityUtils;
import org.json.JSONObject;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Service;

@Service
public class InstamojoPaymentService {

    @Value("${instamojo.api_key}")
    private String apiKey;

    @Value("${instamojo.auth_token}")
    private String authToken;

    @Value("${instamojo.sandbox_url}")
    private String sandboxUrl;

    @Value("${instamojo.success_url}")
    private String successUrl;

    @Value("${instamojo.failure_url}")
    private String failureUrl;

    public String createPaymentRequest(int amount, String buyerName, String email, String phone) throws Exception {
        String url = sandboxUrl + "/payment_requests/";

        JSONObject data = new JSONObject();
        data.put("purpose", "Food Order Payment");
        data.put("amount", String.format("%.2f", amount / 100.0));
        data.put("buyer_name", buyerName);
        data.put("email", email);
        data.put("phone", phone);
        data.put("redirect_url", successUrl);
        data.put("allow_repeated_payments", false);

        CloseableHttpClient client = HttpClients.createDefault();
        HttpPost post = new HttpPost(url);
        post.setHeader("X-Api-Key", apiKey);
        post.setHeader("X-Auth-Token", authToken);
        post.setHeader("Content-Type", "application/json");

        post.setEntity(new StringEntity(data.toString()));

        try (CloseableHttpResponse response = client.execute(post)) {
            String resp = EntityUtils.toString(response.getEntity());
            JSONObject jsonResponse = new JSONObject(resp);

            if (jsonResponse.has("payment_request")) {
                return jsonResponse.getJSONObject("payment_request").getString("longurl"); // Payment URL to redirect
            } else {
                throw new Exception("Failed to create payment request: " + resp);
            }
        }
    }
}
