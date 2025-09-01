package com.drinkina.auth.otpService;

import com.drinkina.auth.entity.VerificationCode;
import com.drinkina.auth.repository.VerificationCodeRepository;
import com.drinkina.auth.service.SmsSender;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.time.Instant;
import java.time.temporal.ChronoUnit;
import java.util.Optional;
import java.util.Random;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

@Service
public class OtpService {
    private static final Logger logger = LoggerFactory.getLogger(OtpService.class);
    private final SmsSender smsSender;
    private final VerificationCodeRepository verificationCodeRepository;
    private final Random random = new Random();

    public OtpService(SmsSender smsSender, VerificationCodeRepository verificationCodeRepository) {
        this.smsSender = smsSender;
        this.verificationCodeRepository = verificationCodeRepository;
    }

    // --- Generate, save, and send OTP ---
    @Transactional
    public String createAndSendCode(String phone) {
        try {
            String code = String.format("%06d", random.nextInt(1_000_000));

            // Delete old codes for the same phone
            verificationCodeRepository.deleteByPhone(phone);

            VerificationCode vc = new VerificationCode();
            vc.setPhone(phone);
            vc.setCodeHash(code);
            vc.setCreatedAt(Instant.now());
            vc.setExpiresAt(Instant.now().plus(5, ChronoUnit.MINUTES));
            vc.setAttempts(0);

            verificationCodeRepository.save(vc);

            smsSender.send(phone, "Your Drinkina code is: " + code);

            System.out.println("OTP for " + phone + ": " + code);
            return code;
        } catch (Exception e) {
            System.err.println("Error creating OTP: " + e.getMessage());
            return null;
        }
    }

    // --- Verify OTP ---
    public boolean verifyCode(String phone, String code) {
        Optional<VerificationCode> latest = verificationCodeRepository
                .findTopByPhoneOrderByCreatedAtDesc(phone);

        return latest
                .filter(vc -> vc.getCodeHash().equals(code))
                .filter(vc -> vc.getExpiresAt().isAfter(Instant.now()))
                .isPresent();
    }
}
