package com.metacoding.springv2.board;

import java.util.List;
import java.util.Optional;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;

public interface BoardRepository extends JpaRepository<Board, Integer> {

    // 게시글 목록 조회 시 유저를 함께 조회해서 N+1을 방지한다.
    @Query("select b from Board b join fetch b.user")
    List<Board> findAllJoinUser();

    // 게시글 상세 조회 시 유저를 함께 조회해서 N+1을 방지한다.
    @Query("select b from Board b join fetch b.user where b.id = :id")
    Optional<Board> findByIdJoinUser(@Param("id") Integer id);
}
