package com.drinkina.auth.service;

public interface SmsSender {
    void send(String toPhoneE164, String message);
}
