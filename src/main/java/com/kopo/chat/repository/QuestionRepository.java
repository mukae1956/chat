package com.kopo.chat.repository;

import com.kopo.chat.entity.Question;
import org.springframework.data.jpa.repository.JpaRepository;
import java.util.List;
import java.util.Optional;

public interface QuestionRepository extends JpaRepository<Question, Long> {

    // 질문으로 찾기
    Optional<Question> findByQuestion(String question);
    // 버튼에 표시할 질문만 조회
    List<Question> findByFavoriteTrueOrderByUsageCountDesc();
    // 즐겨찾기 질문 삭제
    void deleteByFavoriteTrue();
}
