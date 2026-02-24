package com.metacoding.springv2.board;

import com.metacoding.springv2.user.User;
import jakarta.validation.constraints.NotEmpty;
import jakarta.validation.constraints.Size;
import lombok.Data;

public class BoardRequest {

    @Data
    public static class SaveDTO {
        @NotEmpty
        @Size(min = 2, max = 30)
        private String title;

        @NotEmpty
        @Size(min = 2, max = 300)
        private String content;

        public Board toEntity(User user) {
            return Board.builder()
                    .title(title)
                    .content(content)
                    .user(user)
                    .build();
        }
    }

    @Data
    public static class UpdateDTO {
        @NotEmpty
        @Size(min = 2, max = 30)
        private String title;

        @NotEmpty
        @Size(min = 2, max = 300)
        private String content;
    }
}
