package com.metacoding.springv2.reply;

import com.metacoding.springv2.board.Board;
import com.metacoding.springv2.user.User;
import jakarta.validation.constraints.NotEmpty;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Size;
import lombok.Data;

public class ReplyRequest {

    @Data
    public static class SaveDTO {
        @NotEmpty
        @Size(max = 100)
        private String comment;

        @NotNull
        private Integer boardId;

        public Reply toEntity(User user, Board board) {
            return Reply.builder()
                    .comment(comment)
                    .user(user)
                    .board(board)
                    .build();
        }
    }
}
