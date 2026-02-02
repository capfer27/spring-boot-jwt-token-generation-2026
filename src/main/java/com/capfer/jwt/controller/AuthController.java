package com.capfer.jwt.controller;

import com.capfer.jwt.service.TokenService;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.security.core.Authentication;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
public class AuthController {

    private static final Logger LOGGER = LoggerFactory.getLogger(AuthController.class);

    public final TokenService tokenService;

    public AuthController(TokenService tokenService) {
        this.tokenService = tokenService;
    }

    @PostMapping(path = "/token")
    public String token(Authentication authentication) {
        LOGGER.info("Generating token for user: '{}'", authentication.getName());
        String token = tokenService.generateToken(authentication);
        LOGGER.debug("Token granted: {}", token);
        return token;
    }
}
