package com.kopo.chat.entity;

import jakarta.persistence.*;

import java.time.LocalDateTime;

@Entity
@Table(name = "QUESTION")
public class Question {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(nullable = false, length = 50)
    private String title;

    @Column(nullable = false, length= 1000)
    private String question;

    @Column(name = "USAGE_COUNT")
    private Integer usageCount = 0;

    @Column(name = "FAVORITE")
    private Boolean favorite = false;

    private LocalDateTime createdAt = LocalDateTime.now();

    public Long getId(){
        return id;
    }
    public String getTitle(){
        return title;
    }
    public String getQuestion(){
        return question;
    }
    public LocalDateTime getCreateAt(){
        return createdAt;
    }
    protected Question(){}
    public Integer getUsageCount() {
        return usageCount;
    }

    public Boolean getFavorite() {
        return favorite;
    }

    public void increaseUsageCount() {
        if (this.usageCount == null) {
            this.usageCount = 0;
        }
        this.usageCount++;
    }

    public void markAsFavorite() {
        this.favorite = true;
    }

    public Question(String title, String question){
        this.title = title;
        this.question = question;
        this.usageCount = 0;
        this.favorite = false;
    }
}
