package com.example.board.service;

import com.example.board.domain.Board;
import com.example.board.mapper.BoardMapper;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;

import java.util.HashMap;
import java.util.Map;

@Service
@RequiredArgsConstructor
public class BoardService {

    private final BoardMapper boardMapper;

    public List<Board> findAll() {
        return boardMapper.findAll();
    }

    public void save(Board board) {
        boardMapper.save(board);
    }

    public Board findById(Long id) {
        boardMapper.increaseViews(id);
        return boardMapper.findById(id);
    }

    public void delete(Long id) {
        boardMapper.delete(id);
    }

    public void update(Board board) {
        boardMapper.update(board);
    }

    public List<Board> search(String searchType, String keyword) {
        Map<String, Object> params = new HashMap<>();
        params.put("searchType", searchType);
        params.put("keyword", keyword);
        return boardMapper.search(params);
    }
}
