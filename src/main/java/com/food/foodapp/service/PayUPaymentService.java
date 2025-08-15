package com.food.foodapp.service;

import org.apache.commons.codec.digest.DigestUtils;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Service;

import java.util.HashMap;
import java.util.Map;
import java.util.UUID;

@Service
public class PayUPaymentService {

    @Value("${payu.merchant_key}")
    private String merchantKey;

    @Value("${payu.merchant_salt}")
    private String merchantSalt;

    @Value("${payu.success_url}")
    private String successUrl;

    @Value("${payu.failure_url}")
    private String failureUrl;

    @Value("${payu.base_url}")
    private String baseUrl;

    // Generate order params and hash to send to PayU
    public Map<String, String> createPaymentOrder(int amount, String firstname, String email, String phone) {
        String txnid = UUID.randomUUID().toString().replace("-", "").substring(0, 20);

        String productinfo = "Food Payment";

        Map<String, String> params = new HashMap<>();
        params.put("key", merchantKey);
        params.put("txnid", txnid);
        params.put("amount", String.format("%.2f", amount / 100.0)); // Convert paise to rupees decimal
        params.put("productinfo", productinfo);
        params.put("firstname", firstname);
        params.put("email", email);
        params.put("phone", phone);
        params.put("surl", successUrl);
        params.put("furl", failureUrl);
        params.put("service_provider", "payu_paisa");

        // Generate hash: key|txnid|amount|productinfo|firstname|email|||||||||||salt
        String hashString = merchantKey + "|" + txnid + "|" + params.get("amount") + "|" + productinfo + "|" + firstname + "|" + email + "|||||||||||" + merchantSalt;
        String hash = DigestUtils.sha512Hex(hashString);
        params.put("hash", hash);

        return params;
    }

    public String getPayUBaseUrl() {
        return baseUrl + "/_payment";
    }
}
