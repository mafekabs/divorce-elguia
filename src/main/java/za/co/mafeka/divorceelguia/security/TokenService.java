package za.co.mafeka.divorceelguia.security;

import io.jsonwebtoken.Claims;
import io.jsonwebtoken.Jwts;
import io.jsonwebtoken.security.Keys;
import lombok.AllArgsConstructor;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.security.core.Authentication;
import org.springframework.security.core.GrantedAuthority;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.security.oauth2.jose.jws.MacAlgorithm;
import org.springframework.security.oauth2.jwt.JwsHeader;
import org.springframework.security.oauth2.jwt.JwtClaimsSet;
import org.springframework.security.oauth2.jwt.JwtEncoder;
import org.springframework.security.oauth2.jwt.JwtEncoderParameters;
import org.springframework.stereotype.Component;
import org.springframework.stereotype.Service;

import javax.crypto.SecretKey;
import java.nio.charset.StandardCharsets;
import java.time.Instant;
import java.util.Date;
import java.util.stream.Collectors;

@Component
public class JWTUtil {
    private final JwtEncoder jwtEncoder;
    private final JwtProperties props;

    private final long EXPIRATION_TIME = 1000 * 60 * 60; // 1 hour

    public JWTUtil(JwtEncoder jwtEncoder, JwtProperties props) {
        this.jwtEncoder = jwtEncoder;
        this.props = props;
    }

    @Service
    public class TokenService {

        private final JwtEncoder jwtEncoder;
        private final JwtProperties props;

        public TokenService(JwtEncoder jwtEncoder, JwtProperties props) {
            this.jwtEncoder = jwtEncoder;
            this.props = props;
        }

        public String generateToken(Authentication auth) {
            Instant now = Instant.now();
            String scope = auth.getAuthorities().stream()
                    .map(GrantedAuthority::getAuthority)
                    .collect(Collectors.joining(" "));

            JwtClaimsSet claims = JwtClaimsSet.builder()
                    .issuer(props.issuer())
                    .issuedAt(now)
                    .expiresAt(now.plus(props.accessTokenTtl()))
                    .subject(auth.getName())
                    .claim("scope", scope)
                    .build();

            JwsHeader header = JwsHeader.with(MacAlgorithm.HS256).build();
            return jwtEncoder.encode(JwtEncoderParameters.from(header, claims)).getTokenValue();
        }
    }
}