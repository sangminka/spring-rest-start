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
}