package com.metacoding.springv2.user;

import java.sql.Timestamp;

import lombok.Getter;
import lombok.Setter;

public class UserResponse {

    @Setter
    @Getter
    public static class FindByIdDTO {
        private Integer id;
        private String username;
        private String email;
        private String roles;
        private Timestamp createdAt;

        public FindByIdDTO(User user) {
            this.id = user.getId();
            this.username = user.getUsername();
            this.email = user.getEmail();
            this.roles = user.getRoles();
            this.createdAt = user.getCreatedAt();
        }
    }
}
