package com.example.board.controller;

import com.example.board.domain.Board;
import com.example.board.service.BoardService;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;

@Controller
@RequiredArgsConstructor
@RequestMapping("/board")
public class BoardController {

    private final BoardService boardService;

    @GetMapping(value = {"/", "/list"})
    public String list(@RequestParam(required = false) String searchType,
                       @RequestParam(required = false) String keyword,
                       Model model) {
        if (keyword != null && !keyword.trim().isEmpty()) {
            model.addAttribute("boards", boardService.search(searchType, keyword));
        } else {
            model.addAttribute("boards", boardService.findAll());
        }
        return "board/list";
    }

    @GetMapping("/{id}")
    public String view(@PathVariable Long id, Model model) {
        model.addAttribute("board", boardService.findById(id));
        return "board/view";
    }

    @GetMapping("/write")
    public String writeForm() {
        return "board/write";
    }

    @PostMapping("/write")
    public String write(Board board) {
        boardService.save(board);
        return "redirect:/board/list";
    }

    @PostMapping("/delete/{id}")
    public String delete(@PathVariable Long id, @RequestParam String password) {
        Board board = boardService.findById(id);
        if (board.getPassword().equals(password)) {
            boardService.delete(id);
            return "redirect:/board/list";
        }
        return "redirect:/board/" + id;
    }

    @GetMapping("/edit/{id}")
    public String editForm(@PathVariable Long id, Model model) {
        model.addAttribute("board", boardService.findById(id));
        return "board/edit";
    }

    @PostMapping("/edit/{id}")
    public String edit(@PathVariable Long id, @RequestParam String password, Board board) {
        Board existingBoard = boardService.findById(id);
        if (existingBoard.getPassword().equals(password)) {
            existingBoard.setTitle(board.getTitle());
            existingBoard.setContent(board.getContent());
            boardService.update(existingBoard);
            return "redirect:/board/" + id;
        }
        return "redirect:/board/edit/" + id;
    }
}
