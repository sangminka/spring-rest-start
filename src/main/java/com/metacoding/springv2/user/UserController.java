package com.metacoding.springv2.user;

import org.springframework.http.ResponseEntity;
import org.springframework.validation.Errors;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RestController;

import com.metacoding.springv2._core.util.JwtUtil;
import com.metacoding.springv2._core.util.Resp;

import jakarta.servlet.http.HttpServletRequest;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;

@RequiredArgsConstructor
@RestController
public class UserController {

    private final UserService userService;

    @PostMapping("/join")
    public ResponseEntity<?> join(@Valid @RequestBody UserRequest.JoinDTO joinDTO, Errors errors) {
        UserResponse.FindByIdDTO respDTO = userService.join(joinDTO);
        return Resp.ok(respDTO);
    }

    @PostMapping("/login")
    public ResponseEntity<?> login(@Valid @RequestBody UserRequest.LoginDTO loginDTO, Errors errors) {
        String jwt = userService.login(loginDTO);
        return ResponseEntity.ok().header(JwtUtil.HEADER, JwtUtil.TOKEN_PREFIX + jwt).body(Resp.ok(null).getBody());
    }

    @GetMapping("/check-username")
    public ResponseEntity<?> checkUsername(String username) {
        userService.checkUsername(username);
        return Resp.ok("사용 가능한 유저네임입니다");
    }

    @PutMapping("/api/users/{id}")
    public ResponseEntity<?> update(@PathVariable("id") Integer id, @Valid @RequestBody UserRequest.UpdateDTO updateDTO,
            Errors errors, HttpServletRequest request) {
        // 인증 체크 (Interceptor/Filter에서 처리했겠지만, 본인 확인 로직 필요 시 추가)
        UserResponse.FindByIdDTO respDTO = userService.update(id, updateDTO);
        return Resp.ok(respDTO);
    }

    /**
     * 회원 정보 보기
     * 
     * @param id
     * @return
     */
    @GetMapping("/api/users/{id}")
    public ResponseEntity<?> findById(@PathVariable("id") Integer id) {
        UserResponse.FindByIdDTO respDTO = userService.findById(id);
        return Resp.ok(respDTO);
    }
}
