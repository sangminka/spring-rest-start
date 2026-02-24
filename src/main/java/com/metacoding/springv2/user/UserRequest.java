package com.metacoding.springv2.user;

import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;

import jakarta.validation.constraints.NotEmpty;
import jakarta.validation.constraints.Size;
import lombok.Data;

public class UserRequest {

    @Data
    public static class JoinDTO {
        @NotEmpty
        @Size(min = 2, max = 20)
        private String username;

        @NotEmpty
        @Size(min = 4, max = 20)
        private String password;

        @NotEmpty
        @Size(min = 4, max = 50)
        private String email;

        public User toEntity(BCryptPasswordEncoder passwordEncoder) {
            return User.builder()
                    .username(username)
                    .password(passwordEncoder.encode(password))
                    .email(email)
                    .roles("USER")
                    .build();
        }
    }

    @Data
    public static class LoginDTO {
        @NotEmpty
        @Size(min = 2, max = 20)
        private String username;

        @NotEmpty
        @Size(min = 4, max = 20)
        private String password;
    }

    @Data
    public static class UpdateDTO {
        @NotEmpty
        @Size(min = 4, max = 20)
        private String password;

        @NotEmpty
        @Size(min = 4, max = 50)
        private String email;
    }
}
