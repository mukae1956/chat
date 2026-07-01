package com.kopo.chat.controller;

import com.kopo.chat.entity.Question;
import com.kopo.chat.service.QuestionService;
import jakarta.validation.Valid;
import jakarta.validation.constraints.NotBlank;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/questions")
public class QuestionController {

    private final QuestionService questionService;

    public QuestionController(QuestionService questionService) {
        this.questionService = questionService;
    }

    public record QuestionRequest(
            @NotBlank String title,
            @NotBlank String question
    ) {}

    @GetMapping
    public List<Question> findAll() {
        return questionService.findAll();
    }

    @PostMapping
    public Question save(@RequestBody @Valid QuestionRequest request) {
        return questionService.save(request.title(), request.question());
    }

    @DeleteMapping("/{id}")
    @ResponseStatus(HttpStatus.NO_CONTENT)
    public void delete(@PathVariable Long id) {
        questionService.delete(id);
    }

    @DeleteMapping
    @ResponseStatus(HttpStatus.NO_CONTENT)
    public void deleteAllFavorites() {
        questionService.deleteAllFavorites();
    }
}