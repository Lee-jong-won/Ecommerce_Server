package jongwon.e_commerce.common.authorization;

import lombok.AllArgsConstructor;
import lombok.Getter;


@Getter
@AllArgsConstructor
public class MemberContext {

    private final Long memberId;
    private final Role role;

}
