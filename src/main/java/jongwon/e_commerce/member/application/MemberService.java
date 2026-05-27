package jongwon.e_commerce.member.application;

import jongwon.e_commerce.common.application.ClockHolder;
import jongwon.e_commerce.common.application.UuidHolder;
import jongwon.e_commerce.member.domain.Member;
import jongwon.e_commerce.member.domain.MemberCreate;
import jongwon.e_commerce.member.repository.MemberRepository;
import lombok.Builder;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

@Service
@Builder
@RequiredArgsConstructor
@Transactional(readOnly = true)
public class MemberService {

    private final MemberRepository memberRepository;
    private final UuidHolder uuidHolder;
    private final ClockHolder clockHolder;

    @Transactional
    public Member create(MemberCreate memberCreate){
        Member member = createMember(memberCreate);
        memberRepository.save(member);
        return member;
    }

    public static Member createMember(MemberCreate memberCreate){

        return new Member(
                memberCreate.getLoginId(),
                memberCreate.getPassword(),
                memberCreate.getMemberName(),
                memberCreate.getEmail(),
                memberCreate.getAddr());
    }

}
