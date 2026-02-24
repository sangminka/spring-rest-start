package com.metacoding.springv2.reply;

import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import com.metacoding.springv2._core.handler.ex.Exception403;
import com.metacoding.springv2._core.handler.ex.Exception404;
import com.metacoding.springv2.board.Board;
import com.metacoding.springv2.board.BoardRepository;
import com.metacoding.springv2.user.User;

import lombok.RequiredArgsConstructor;

@RequiredArgsConstructor
@Service
public class ReplyService {
    private final ReplyRepository replyRepository;
    private final BoardRepository boardRepository;

    @Transactional
    public ReplyResponse.DTO save(ReplyRequest.SaveDTO saveDTO, User sessionUser) {
        Board boardPS = boardRepository.findById(saveDTO.getBoardId())
                .orElseThrow(() -> new Exception404("해당 게시글을 찾을 수 없습니다 : " + saveDTO.getBoardId()));

        Reply replyPS = replyRepository.save(saveDTO.toEntity(sessionUser, boardPS));
        return new ReplyResponse.DTO(replyPS);
    }

    @Transactional
    public void delete(Integer id, User sessionUser) {
        Reply replyPS = replyRepository.findById(id)
                .orElseThrow(() -> new Exception404("해당 댓글을 찾을 수 없습니다 : " + id));

        if (replyPS.getUser().getId() != sessionUser.getId()) {
            throw new Exception403("댓글을 삭제할 권한이 없습니다");
        }

        replyRepository.delete(replyPS);
    }
}
