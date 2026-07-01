package com.kopo.chat.service;

import com.kopo.chat.entity.Question;
import com.kopo.chat.repository.QuestionRepository;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;

@Service
public class QuestionService {

    private final QuestionRepository questionRepository;

    public QuestionService(QuestionRepository questionRepository){
        this.questionRepository = questionRepository;
    }

    @Transactional(readOnly = true)
    public List<Question> findAll() {
        return questionRepository.findByFavoriteTrueOrderByUsageCountDesc();
    }

    @Transactional
    public Question save(String title, String question) {
        Question que = new Question(title, question);
        que.markAsFavorite(); // 수동 저장 API로 등록한 질문은 바로 버튼에 보이게 하고 싶으면 유지
        return questionRepository.save(que);
    }

    @Transactional
    public void delete(Long id){
        questionRepository.deleteById(id);
    }
    @Transactional
    public void deleteAllFavorites() {
        questionRepository.deleteByFavoriteTrue();
    }

    @Transactional
    public void recordQuestionUse(String questionText) {
        if (questionText == null || questionText.isBlank()) {
            return;
        }

        String trimmedQuestion = questionText.trim();

        Question question = questionRepository.findByQuestion(trimmedQuestion)
                .orElseGet(() -> new Question(makeTitle(trimmedQuestion), trimmedQuestion));

        question.increaseUsageCount();

        if (question.getUsageCount() >= 3) {
            question.markAsFavorite();
        }

        questionRepository.save(question);
    }

    private String makeTitle(String questionText) {
        if (questionText.length() <= 15) {
            return questionText;
        }
        return questionText.substring(0, 15) + "...";
    }

}