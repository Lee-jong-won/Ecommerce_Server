package jongwon.e_commerce.member.domain;

import jongwon.e_commerce.member.exception.WrongPasswordException;
import jongwon.e_commerce.mock.stub.TestClockHolder;
import org.junit.jupiter.api.Test;

import static org.assertj.core.api.Assertions.assertThat;
import static org.junit.jupiter.api.Assertions.assertThrows;

class MemberTest {

    @Test
    void login시_lastLogin값이_변경된다(){
        // given
        Member member = Member.builder().lastLoginAt(100L).build();
        long loginAt = new TestClockHolder(300L).mills();

        // when
        Member loginMember = member.login(loginAt);

        // then
        assertThat(loginMember.getLastLoginAt()).isEqualTo(loginAt);
    }

    @Test
    void 비밀번호_불일치시_예외가_발생한다(){
        // given
        Member member = Member.builder().password("1234").build();

        // when && then
        assertThrows(WrongPasswordException.class, () -> member.checkPassword("0000"));
    }

}