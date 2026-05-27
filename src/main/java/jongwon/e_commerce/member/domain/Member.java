package jongwon.e_commerce.member.domain;

import jongwon.e_commerce.member.exception.WrongPasswordException;
import lombok.Builder;
import lombok.Getter;

@Getter
public class Member {

    private final Long memberId;
    private final String loginId;
    private final String password;
    private final String memberName;
    private final String email;
    private final String addr;
    private final Long lastLoginAt;

    public Member(String loginId, String password, String memberName, String email, String addr){
        this(null, loginId, password, memberName, email, addr, null);
    }

    @Builder
    public Member(Long memberId,
                  String loginId,
                  String password,
                  String memberName,
                  String email,
                  String addr,
                  Long lastLoginAt){
        this.memberId = memberId;
        this.loginId = loginId;
        this.password = password;
        this.memberName = memberName;
        this.email = email;
        this.addr = addr;
        this.lastLoginAt = lastLoginAt;
    }

    public void checkPassword(String password){
        if(!this.password.equals(password))
            throw new WrongPasswordException();
    }

    public Member login(Long lastLoginAt){
        return Member.builder().
                memberId(memberId).
                password(password).
                loginId(loginId).
                memberName(memberName).
                email(email).
                addr(addr).
                lastLoginAt(lastLoginAt).build();
    }
}
