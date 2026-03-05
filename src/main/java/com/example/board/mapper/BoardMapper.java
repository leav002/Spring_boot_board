package com.example.board.mapper;

import com.example.board.domain.Board;
import org.apache.ibatis.annotations.Mapper;

import java.util.List;
import java.util.Map;

@Mapper
public interface BoardMapper {
    List<Board> findAll();
    void save(Board board);
    Board findById(Long id);
    void delete(Long id);
    void update(Board board);
    void increaseViews(Long id);
    List<Board> search(Map<String, Object> params);
}
