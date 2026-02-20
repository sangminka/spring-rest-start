package com.metacoding.springv2.auth;

import com.metacoding.springv2.user.User;

import lombok.Getter;
import lombok.Setter;

public class AuthResponse {

    @Getter
    @Setter
    public static class DTO {
        private Integer id;
        private String username;
        private String roles;

        public DTO(User user) {
            this.id = user.getId();
            this.username = user.getUsername();
            this.roles = user.getRoles();
        }

    }

}