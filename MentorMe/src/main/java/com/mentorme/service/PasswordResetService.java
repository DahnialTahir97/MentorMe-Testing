package com.mentorme.service;

import com.mentorme.model.PasswordResetToken;
import com.mentorme.model.UserAccount;
import com.mentorme.repository.PasswordResetTokenRepository;
import com.mentorme.repository.UserAccountRepository;
import jakarta.mail.internet.MimeMessage;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.mail.javamail.JavaMailSender;
import org.springframework.mail.javamail.MimeMessageHelper;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.nio.charset.StandardCharsets;
import java.security.MessageDigest;
import java.security.SecureRandom;
import java.time.Instant;
import java.time.temporal.ChronoUnit;
import java.util.Base64;
import java.util.HexFormat;
import java.util.Locale;

@Service
public class PasswordResetService {
    private final UserAccountRepository users;
    private final PasswordResetTokenRepository tokens;
    private final PasswordEncoder encoder;
    private final JavaMailSender mailSender;
    private final SecureRandom random = new SecureRandom();

    @Value("${mentorme.app.base-url}") private String baseUrl;
    @Value("${spring.mail.username:}") private String mailFrom;

    public PasswordResetService(UserAccountRepository users, PasswordResetTokenRepository tokens,
            PasswordEncoder encoder, JavaMailSender mailSender) {
        this.users=users; this.tokens=tokens; this.encoder=encoder; this.mailSender=mailSender;
    }

    @Transactional
    public void requestReset(String email) {
        String normalized=email == null ? "" : email.trim().toLowerCase(Locale.ROOT);
        if (normalized.isBlank()) return;
        UserAccount user=users.findByEmailIgnoreCase(normalized).orElse(null);
        if (user == null) return;

        String rawToken=newToken();
        tokens.deleteByUserId(user.getUserId());
        tokens.save(new PasswordResetToken(user.getUserId(), sha256(rawToken), Instant.now().plus(30, ChronoUnit.MINUTES)));

        if (mailFrom == null || mailFrom.isBlank() || baseUrl == null || baseUrl.isBlank()) {
            throw new IllegalStateException("Password reset email is not configured.");
        }
        String link=baseUrl.replaceAll("/+$", "") + "/reset-password?token=" + rawToken;
        MimeMessage message=mailSender.createMimeMessage();
        try {
            MimeMessageHelper helper=new MimeMessageHelper(message, StandardCharsets.UTF_8.name());
            helper.setFrom(mailFrom);
            helper.setTo(user.getEmail());
            helper.setSubject("Reset your MentorMe password");
            helper.setText("Hello " + user.getFullName() + ",\n\nUse this secure link to reset your MentorMe password. It expires in 30 minutes and can only be used once:\n\n" + link + "\n\nIf you did not request this, you can ignore this email.", false);
            mailSender.send(message);
        } catch (Exception ex) {
            throw new IllegalStateException("Unable to send password reset email.", ex);
        }
    }

    @Transactional
    public boolean resetPassword(String rawToken, String newPassword) {
        if (rawToken == null || rawToken.isBlank() || newPassword == null || newPassword.length() < 8 || newPassword.length() > 72) return false;
        PasswordResetToken token=tokens.findByTokenHashAndUsedAtIsNull(sha256(rawToken)).orElse(null);
        if (token == null || token.getExpiresAt().isBefore(Instant.now())) return false;
        UserAccount user=users.findById(token.getUserId()).orElse(null);
        if (user == null) return false;
        user.setPassword(encoder.encode(newPassword));
        users.save(user);
        token.setUsedAt(Instant.now());
        tokens.save(token);
        tokens.deleteByUserId(user.getUserId());
        return true;
    }

    private String newToken() {
        byte[] bytes=new byte[32]; random.nextBytes(bytes);
        return Base64.getUrlEncoder().withoutPadding().encodeToString(bytes);
    }
    private String sha256(String value) {
        try { return HexFormat.of().formatHex(MessageDigest.getInstance("SHA-256").digest(value.getBytes(StandardCharsets.UTF_8))); }
        catch (Exception ex) { throw new IllegalStateException("Token hashing unavailable.", ex); }
    }
}
