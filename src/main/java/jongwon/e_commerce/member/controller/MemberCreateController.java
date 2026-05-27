package jongwon.e_commerce.member.controller;

import jongwon.e_commerce.member.application.MemberService;
import jongwon.e_commerce.member.domain.Member;
import jongwon.e_commerce.member.domain.MemberCreate;
import lombok.Builder;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/api/users")
@Builder
@RequiredArgsConstructor
public class MemberCreateController {

    private final MemberService memberService;

    @PostMapping("/create")
    public ResponseEntity<MemberResponse> create(@RequestBody MemberCreate memberCreate){
        Member member = memberService.create(memberCreate);
        return ResponseEntity.status(HttpStatus.CREATED).body(MemberResponse.from(member));
    }

}
