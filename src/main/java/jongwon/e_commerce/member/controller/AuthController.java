package jongwon.e_commerce.member.controller;


import jongwon.e_commerce.member.application.AuthService;
import jongwon.e_commerce.member.domain.LoginForm;
import lombok.Builder;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/api/users")
@Builder
@RequiredArgsConstructor
public class AuthController {

    private final AuthService authService;

    @PostMapping("/login")
    public ResponseEntity<String> create(@RequestBody LoginForm loginForm){
        String token = authService.login(loginForm);
        return ResponseEntity.ok(token);
    }

}
