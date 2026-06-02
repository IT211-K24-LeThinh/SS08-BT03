package com.re.ss08.aspect;

import jakarta.servlet.http.HttpServletRequest;
import org.aspectj.lang.annotation.Aspect;
import org.aspectj.lang.annotation.Before;
import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Component;
import org.springframework.web.server.ResponseStatusException;

@Aspect
@Component
public class PaymentSecurityAspect {
    private static final String DEFAULT_OTP = "123456";
    private final HttpServletRequest request;

    public PaymentSecurityAspect(HttpServletRequest request) {
        this.request = request;
    }

    @Before("@annotation(com.re.ss08.annotation.RequireOtp)")
    public void validateOtp() {
        String otp = request.getHeader("X-OTP");
        if (!DEFAULT_OTP.equals(otp)) {
            throw new ResponseStatusException(HttpStatus.UNAUTHORIZED, "Invalid OTP");
        }
    }

    @Before("@annotation(com.re.ss08.annotation.RequireManagerApproval)")
    public void validateManagerRole() {
        String role = request.getHeader("X-Role");
        if (!"MANAGER".equals(role)) {
            throw new ResponseStatusException(HttpStatus.FORBIDDEN, "Manager role required");
        }
    }
}
