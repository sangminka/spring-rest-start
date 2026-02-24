package com.metacoding.springv2.board;

import java.util.List;
import java.util.stream.Collectors;

import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import com.metacoding.springv2._core.handler.ex.Exception403;
import com.metacoding.springv2._core.handler.ex.Exception404;
import com.metacoding.springv2.user.User;

import lombok.RequiredArgsConstructor;

@RequiredArgsConstructor
@Transactional(readOnly = true)
@Service
public class BoardService {

    private final BoardRepository boardRepository;

    @Transactional
    public BoardResponse.FindByIdDTO save(BoardRequest.SaveDTO saveDTO, User sessionUser) {
        Board boardPS = boardRepository.save(saveDTO.toEntity(sessionUser));
        return new BoardResponse.FindByIdDTO(boardPS);
    }

    @Transactional
    public BoardResponse.FindByIdDTO update(Integer id, BoardRequest.UpdateDTO updateDTO, User sessionUser) {
        Board boardPS = boardRepository.findById(id)
                .orElseThrow(() -> new Exception404("해당 id의 게시글을 찾을 수 없습니다 : " + id));

        // 권한 체크
        if (boardPS.getUser().getId() != sessionUser.getId()) {
            throw new Exception403("게시글을 수정할 권한이 없습니다");
        }

        boardPS.update(updateDTO.getTitle(), updateDTO.getContent());
        return new BoardResponse.FindByIdDTO(boardPS);
    }

    @Transactional
    public void delete(Integer id, User sessionUser) {
        Board boardPS = boardRepository.findById(id)
                .orElseThrow(() -> new Exception404("해당 id의 게시글을 찾을 수 없습니다 : " + id));

        // 권한 체크
        if (boardPS.getUser().getId() != sessionUser.getId()) {
            throw new Exception403("게시글을 삭제할 권한이 없습니다");
        }

        boardRepository.delete(boardPS);
    }

    /**
     * 게시글 목록 조회
     */
    public List<BoardResponse.FindAllDTO> findAll() {
        List<Board> boards = boardRepository.findAllJoinUser();
        return boards.stream().map(board -> new BoardResponse.FindAllDTO(board)).collect(Collectors.toList());
    }

    /**
     * 게시글 상세 조회
     */
    public BoardResponse.FindByIdDTO findById(Integer id) {
        Board boardPS = boardRepository.findByIdJoinUser(id)
                .orElseThrow(() -> new Exception404("해당 id의 게시글을 찾을 수 없습니다 : " + id));
        return new BoardResponse.FindByIdDTO(boardPS);
    }
}
