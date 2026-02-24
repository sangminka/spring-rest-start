package com.metacoding.springv2.board;

import java.util.List;

import org.springframework.http.ResponseEntity;
import org.springframework.security.core.annotation.AuthenticationPrincipal;
import org.springframework.validation.Errors;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RestController;

import com.metacoding.springv2._core.util.Resp;
import com.metacoding.springv2.user.User;

import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;

@RequiredArgsConstructor
@RestController
public class BoardController {

    private final BoardService boardService;

    @PostMapping("/api/boards")
    public ResponseEntity<?> save(@Valid @RequestBody BoardRequest.SaveDTO saveDTO, Errors errors, @AuthenticationPrincipal User user) {
        BoardResponse.FindByIdDTO respDTO = boardService.save(saveDTO, user);
        return Resp.ok(respDTO);
    }

    @GetMapping("/api/boards")
    public ResponseEntity<?> findAll() {
        List<BoardResponse.FindAllDTO> respDTOs = boardService.findAll();
        return Resp.ok(respDTOs);
    }

    /**
     * 게시글 상세보기
     */
    @GetMapping("/api/boards/{id}")
    public ResponseEntity<?> findById(@PathVariable("id") Integer id) {
        BoardResponse.FindByIdDTO respDTO = boardService.findById(id);
        return Resp.ok(respDTO);
    }

    @PutMapping("/api/boards/{id}")
    public ResponseEntity<?> update(@PathVariable("id") Integer id, @Valid @RequestBody BoardRequest.UpdateDTO updateDTO, Errors errors, @AuthenticationPrincipal User user) {
        BoardResponse.FindByIdDTO respDTO = boardService.update(id, updateDTO, user);
        return Resp.ok(respDTO);
    }

    @DeleteMapping("/api/boards/{id}")
    public ResponseEntity<?> delete(@PathVariable("id") Integer id, @AuthenticationPrincipal User user) {
        boardService.delete(id, user);
        return Resp.ok(null);
    }
}
