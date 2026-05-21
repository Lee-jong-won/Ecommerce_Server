package jongwon.e_commerce.common.authorization;

import io.jsonwebtoken.Claims;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import jongwon.e_commerce.common.exception.ForbiddenException;
import jongwon.e_commerce.common.exception.UnauthorizedException;
import lombok.RequiredArgsConstructor;
import org.jspecify.annotations.Nullable;
import org.springframework.stereotype.Component;
import org.springframework.web.servlet.HandlerInterceptor;

@Component
@RequiredArgsConstructor
public class AuthorizeInterceptor implements HandlerInterceptor {

    private final JwtTokenizer jwtTokenizer;

    @Override
    public boolean preHandle(HttpServletRequest request, HttpServletResponse response, Object handler) throws Exception {
        String token = request.getHeader("Authorization");

        if (token == null || token.isEmpty()) {
            throw new UnauthorizedException("인증 토큰이 누락되었습니다.");
        }

        if (token.startsWith("Bearer ")) {
            token = token.substring(7);
        }

        Claims claims = jwtTokenizer.parseToken(token);
        Long memberId = Long.parseLong(claims.getSubject());
        Role role = claims.get("role", Role.class);

        MemberContextHolder.setContext(memberId, role);

        String requestURI = request.getRequestURI();
        if (requestURI.startsWith("/api/admin") && role != Role.ADMIN) {
            throw new ForbiddenException("관리자 권한이 필요한 페이지입니다.");
        }

        return true;
    }

    @Override
    public void afterCompletion(HttpServletRequest request, HttpServletResponse response, Object handler, @Nullable Exception ex) throws Exception {
        MemberContextHolder.clear();
    }
}
