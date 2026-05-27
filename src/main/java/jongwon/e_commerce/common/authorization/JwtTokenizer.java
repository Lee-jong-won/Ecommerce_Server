package jongwon.e_commerce.common.authorization;

import io.jsonwebtoken.Claims;
import io.jsonwebtoken.ExpiredJwtException;
import io.jsonwebtoken.JwtException;
import io.jsonwebtoken.Jwts;
import io.jsonwebtoken.security.Keys;
import jongwon.e_commerce.common.exception.UnauthorizedException;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Component;

import javax.crypto.SecretKey;
import java.nio.charset.StandardCharsets;
import java.util.Date;

@Component
public class JwtTokenizer {

    private final SecretKey secretKey;
    private final long accessTokenExpirationPeriod = 1000L * 60 * 30; // 30분

    public JwtTokenizer(@Value("${jwt.secret}") String secretString) {
        this.secretKey = Keys.hmacShaKeyFor(secretString.getBytes(StandardCharsets.UTF_8));
    }

    /**
     * 1. Access Token 생성 (로그인 성공 시 호출)
     */
    public String generateAccessToken(Long memberId, Role role) {
        Date now = new Date();
        Date expiryDate = new Date(now.getTime() + accessTokenExpirationPeriod);

        return Jwts.builder()
                .subject(String.valueOf(memberId)) // 토큰 주인의 식별자 (Member ID)
                .claim("role", role)
                .issuedAt(now)
                .expiration(expiryDate)
                .signWith(secretKey)               // 비밀키로 서명
                .compact();
    }

    /**
     * 2. 토큰에서 Member ID 추출 (인터셉터에서 호출)
     * 이 메서드는 검증(Validation) 역할도 동시에 수행합니다.
     */
    public Claims parseToken(String token) {
        try {
            return Jwts.parser()
                    .verifyWith(secretKey)
                    .build()
                    .parseSignedClaims(token)
                    .getPayload();
        } catch (ExpiredJwtException e) {
            throw new UnauthorizedException("만료된 토큰입니다.");
        } catch (JwtException | IllegalArgumentException e) {
            throw new UnauthorizedException("유효하지 않은 토큰입니다.");
        }
    }
}
