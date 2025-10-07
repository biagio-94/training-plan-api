package it.hyperfit.trainingplan.service;

import com.nimbusds.jose.JOSEException;
import com.nimbusds.jose.JWSAlgorithm;
import com.nimbusds.jose.JWSHeader;
import com.nimbusds.jose.crypto.MACSigner;
import com.nimbusds.jose.crypto.MACVerifier;
import com.nimbusds.jwt.JWTClaimsSet;
import com.nimbusds.jwt.SignedJWT;
import it.hyperfit.trainingplan.config.JwtProperties;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.text.ParseException;
import java.util.Date;
import java.util.Optional;
import java.util.UUID;

@Service
@RequiredArgsConstructor
public class JwtService {

    private final JwtProperties jwtProperties;

    public Optional<JWTClaimsSet> validateToken(String token) {
        try {
            SignedJWT signedJWT = SignedJWT.parse(token);
            MACVerifier verifier = new MACVerifier(jwtProperties.getSecret().getBytes());

            if (!signedJWT.verify(verifier)) {
                return Optional.empty(); // Signature is invalid
            }

            JWTClaimsSet claimsSet = signedJWT.getJWTClaimsSet();

            // Verify expiration
            if (claimsSet.getExpirationTime().before(new Date())) {
                return Optional.empty(); // Token is expired
            }

            // Verify issuer
            if (!jwtProperties.getIssuer().equals(claimsSet.getIssuer())) {
                return Optional.empty(); // Issuer is incorrect
            }

            return Optional.of(claimsSet);

        } catch (ParseException | JOSEException e) {
            // Log the exception in a real application
            return Optional.empty();
        }
    }

    // This method is for demonstration and would typically be used by an auth service
    public String generateToken(UUID userId) {
        try {
            MACSigner signer = new MACSigner(jwtProperties.getSecret().getBytes());

            JWTClaimsSet claimsSet = new JWTClaimsSet.Builder()
                .subject(userId.toString())
                .issuer(jwtProperties.getIssuer())
                .issueTime(new Date())
                .expirationTime(new Date(System.currentTimeMillis() + jwtProperties.getExpirationMs()))
                .build();

            SignedJWT signedJWT = new SignedJWT(new JWSHeader(JWSAlgorithm.HS256), claimsSet);
            signedJWT.sign(signer);

            return signedJWT.serialize();

        } catch (JOSEException e) {
            throw new RuntimeException("Error signing JWT", e);
        }
    }
}