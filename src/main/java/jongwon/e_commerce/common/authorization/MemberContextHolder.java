package jongwon.e_commerce.common.authorization;


public abstract class MemberContextHolder {

    private static final ThreadLocal<MemberContext> memberContext = new ThreadLocal<>();

    private MemberContextHolder() {}

    public static void setContext(Long memberId, Role role) {
        memberContext.set(new MemberContext(memberId, role));
    }

    public static Long getMemberId() {
        return memberContext.get() != null ? memberContext.get().getMemberId() : null;
    }

    public static Role getRole() {
        return memberContext.get() != null ? memberContext.get().getRole() : null;
    }

    public static void clear() {
        memberContext.remove();
    }
}
