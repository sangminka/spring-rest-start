package com.metacoding.springv2.board;

import java.sql.Timestamp;
import java.util.ArrayList;
import java.util.List;
import java.util.stream.Collectors;

import com.metacoding.springv2.reply.Reply;

import lombok.Data;
import lombok.Getter;

public class BoardResponse {

    @Data
    public static class FindAllDTO {
        private Integer id;
        private String title;
        private String username;
        private Timestamp createdAt;

        public FindAllDTO(Board board) {
            this.id = board.getId();
            this.title = board.getTitle();
            this.username = board.getUser().getUsername();
            this.createdAt = board.getCreatedAt();
        }
    }

    @Data
    public static class FindByIdDTO {
        private Integer id;
        private String title;
        private String content;
        private Integer userId;
        private String username;
        private List<ReplyDTO> replies = new ArrayList<>();

        public FindByIdDTO(Board board) {
            this.id = board.getId();
            this.title = board.getTitle();
            this.content = board.getContent();
            this.userId = board.getUser().getId();
            this.username = board.getUser().getUsername();
            this.replies = board.getReplies().stream().map(r -> new ReplyDTO(r)).collect(Collectors.toList());
        }

        @Getter
        public class ReplyDTO {
            private Integer id;
            private String comment;
            private Integer userId;
            private String username;
            private Timestamp createdAt;

            public ReplyDTO(Reply reply) {
                this.id = reply.getId();
                this.comment = reply.getComment();
                this.userId = reply.getUser().getId();
                this.username = reply.getUser().getUsername();
                this.createdAt = reply.getCreatedAt();
            }
        }
    }
}
