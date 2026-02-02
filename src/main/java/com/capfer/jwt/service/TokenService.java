package com.capfer.jwt.service;

import org.springframework.security.core.Authentication;
import org.springframework.security.core.GrantedAuthority;
import org.springframework.security.oauth2.jwt.JwtClaimsSet;
import org.springframework.security.oauth2.jwt.JwtEncoder;
import org.springframework.security.oauth2.jwt.JwtEncoderParameters;
import org.springframework.stereotype.Service;

import java.time.Instant;
import java.time.temporal.ChronoUnit;
import java.util.stream.Collectors;

@Service
public class TokenService {

    private final JwtEncoder encoder;

    public TokenService(JwtEncoder encoder) {
        this.encoder = encoder;
    }

    public String generateToken(Authentication authentication) {
        /*
         * Generate a signed JWT for the given authentication.
         *
         * Steps:
         * 1. Record the current instant (used for issuedAt and expiresAt).
         * 2. Collect authorities into a single space-separated "scope" string.
         * 3. Build the JwtClaimsSet with standard and custom claims.
         * 4. Encode the claims into a token and return its string value.
         */

        // Current timestamp for issuedAt and to calculate expiry
        Instant now = Instant.now();

        // Convert GrantedAuthority list to a single space-separated string (e.g. "ROLE_USER ROLE_ADMIN")
        String scope = authentication.getAuthorities()
                .stream()
                .map(GrantedAuthority::getAuthority)
                .collect(Collectors.joining(" "));

        // Build the JWT claims:
        // - issuer: identifies who issued the token
        // - issuedAt: when the token was created
        // - expiresAt: when the token becomes invalid (here: 1 hour from now)
        // - subject: the principal (typically username)
        // - claim("scope"): custom claim carrying the authorities
        JwtClaimsSet claimsSet = JwtClaimsSet.builder()
                .issuer("self")
                .issuedAt(now)
//                .expiresAt(now.plusSeconds(3600)) // 3600 seconds = 1 hour
                .expiresAt(now.plus(1, ChronoUnit.HOURS)) // same as above (1 hour)
                .subject(authentication.getName())
                .claim("scope", scope)
                .build();

        return this.encoder
                .encode(JwtEncoderParameters.from(claimsSet))
                .getTokenValue();
    }
}
