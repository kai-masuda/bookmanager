package com.example;

import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;

@Entity
public class Book {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;
    private String title; 
    private String author;
    private String seriesName;
    private boolean isRead;    // 既読フラグ
    private boolean isOwned;   // 所持フラグ

    // JPAの仕様上、引数なしのコンストラクタが必須です
    public Book() {}

    public Book(String title, String author, String seriesName) {
        this.title = title;
        this.author = author;
        this.seriesName = seriesName;
        this.isRead = false;   // 初期値は未読
        this.isOwned = true;   // 初期値は所持
    }

    // Getter と Setter
    public Long getId() { return id; }
    public void setId(Long id) { this.id = id; }

    public String getTitle() { return title; }
    public void setTitle(String title) { this.title = title; }

    public String getAuthor() { return author; }
    public void setAuthor(String author) { this.author = author; }
    
    public String getSeriesName() { return seriesName; }
    public void setSeriesName(String seriesName) { this.seriesName = seriesName; }

    public boolean isRead() { return isRead; }
    public void setRead(boolean isRead) { this.isRead = isRead; }

    public boolean isOwned() { return isOwned; }
    public void setOwned(boolean isOwned) { this.isOwned = isOwned; }
}

