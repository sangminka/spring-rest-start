package com.metacoding.springv2.auth;

import lombok.Getter;
import lombok.Setter;

public class AuthRequest {
    @Getter
    @Setter
    public static class JoinDTO {
        private String username;
        private String password;
        private String email;

    }

    @Getter
    @Setter
    public static class LoginDTO {
        private String username;
        private String password;
    }

    /**
     * 유저네임 중복 체크를 위한 DTO
     */
    @Getter
    @Setter
    public static class UsernameCheckDTO {
        private String username;
    }
}