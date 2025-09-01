package com.drinkina.auth.service;

import com.twilio.Twilio;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Service;
import com.twilio.rest.api.v2010.account.Message;
import com.twilio.type.PhoneNumber;

@Service
public class TwilioSmsSender implements SmsSender {

    @Value("${twilio.account.sid}")
    private String accountSid;

    @Value("${twilio.auth.token}")
    private String authToken;

    @Value("${twilio.from.number}")
    private String fromNumber;

    @Value("${twilio.enabled:true}")
    private boolean enabled;

    @Override
    public void send(String phone, String message) {
        if (!enabled) {
            System.out.println("Dev mode - would send SMS to " + phone + ": " + message);
            return;
        }

        // Initialize Twilio
        Twilio.init(accountSid, authToken);

        Message.creator(
                new PhoneNumber(phone),
                new PhoneNumber(fromNumber),
                message
        ).create();
    }
}
