package jongwon.e_commerce.member.application;

import jongwon.e_commerce.common.application.ClockHolder;
import jongwon.e_commerce.common.authorization.JwtTokenizer;
import jongwon.e_commerce.common.authorization.Role;
import jongwon.e_commerce.member.domain.LoginForm;
import jongwon.e_commerce.member.domain.Member;
import jongwon.e_commerce.member.repository.MemberRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

@Service
@RequiredArgsConstructor
public class AuthService {

    private final JwtTokenizer jwtTokenizer;
    private final MemberRepository memberRepository;
    private final ClockHolder clockHolder;

    @Transactional
    public String login(LoginForm loginForm){
        Member member = memberRepository.getByLoginId(loginForm.getLoginId());
        member.checkPassword(loginForm.getPassword());

        member.login(clockHolder.mills());
        memberRepository.save(member);

        String token = jwtTokenizer.generateAccessToken(member.getMemberId(), Role.USER);

        return token;
    }
}
