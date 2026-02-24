package com.metacoding.springv2.reply;

import org.springframework.http.ResponseEntity;
import org.springframework.security.core.annotation.AuthenticationPrincipal;
import org.springframework.validation.Errors;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RestController;

import com.metacoding.springv2._core.util.Resp;
import com.metacoding.springv2.user.User;

import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;

@RequiredArgsConstructor
@RestController
public class ReplyController {

    private final ReplyService replyService;

    @PostMapping("/api/replies")
    public ResponseEntity<?> save(@Valid @RequestBody ReplyRequest.SaveDTO saveDTO, Errors errors, @AuthenticationPrincipal User user) {
        ReplyResponse.DTO respDTO = replyService.save(saveDTO, user);
        return Resp.ok(respDTO);
    }

    @DeleteMapping("/api/replies/{id}")
    public ResponseEntity<?> delete(@PathVariable("id") Integer id, @AuthenticationPrincipal User user) {
        replyService.delete(id, user);
        return Resp.ok(null);
    }
}
