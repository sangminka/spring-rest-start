package com.metacoding.springv2.user;

import java.util.Optional;

import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import com.metacoding.springv2._core.handler.ex.Exception400;
import com.metacoding.springv2._core.handler.ex.Exception401;
import com.metacoding.springv2._core.handler.ex.Exception404;
import com.metacoding.springv2._core.util.JwtUtil;

import lombok.RequiredArgsConstructor;

@RequiredArgsConstructor
@Service
public class UserService {
    private final UserRepository userRepository;
    private final BCryptPasswordEncoder passwordEncoder;

    @Transactional
    public UserResponse.FindByIdDTO join(UserRequest.JoinDTO joinDTO) {
        // 1. 아이디 중복 검사
        Optional<User> userOP = userRepository.findByUsername(joinDTO.getUsername());
        if (userOP.isPresent()) {
            throw new Exception400("동일한 유저네임이 존재합니다 : " + joinDTO.getUsername());
        }

        // 2. 회원가입
        User userPS = userRepository.save(joinDTO.toEntity(passwordEncoder));

        // 3. DTO 응답
        return new UserResponse.FindByIdDTO(userPS);
    }

    @Transactional(readOnly = true) // 변경감지 안함, 고립성(REPEATABLE READ)
    public String login(UserRequest.LoginDTO loginDTO) {
        User userPS = userRepository.findByUsername(loginDTO.getUsername())
                .orElseThrow(() -> new Exception400("유저네임을 찾을 수 없습니다 : " + loginDTO.getUsername()));

        if (!passwordEncoder.matches(loginDTO.getPassword(), userPS.getPassword())) {
            throw new Exception401("패스워드가 일치하지 않습니다");
        }

        // JWT 생성
        return JwtUtil.create(userPS);
    }

    public void checkUsername(String username) {
        Optional<User> userOP = userRepository.findByUsername(username);
        if (userOP.isPresent()) {
            throw new Exception400("동일한 유저네임이 존재합니다 : " + username);
        }
    }

    @Transactional
    public UserResponse.FindByIdDTO update(Integer id, UserRequest.UpdateDTO updateDTO) {
        User userPS = userRepository.findById(id)
                .orElseThrow(() -> new Exception404("해당 id의 유저를 찾을 수 없습니다 : " + id));

        // password 암호화
        userPS.update(updateDTO.getEmail(), passwordEncoder.encode(updateDTO.getPassword()));
        return new UserResponse.FindByIdDTO(userPS);
    }

    /**
     * 회원 정보 보기
     * 
     * @param id
     * @return
     */
    public UserResponse.FindByIdDTO findById(Integer id) {
        User userPS = userRepository.findById(id)
                .orElseThrow(() -> new Exception404("해당 id의 유저를 찾을 수 없습니다 : " + id));
        return new UserResponse.FindByIdDTO(userPS);
    }
}