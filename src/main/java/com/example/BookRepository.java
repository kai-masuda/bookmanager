package com.example;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface BookRepository extends JpaRepository<Book, Long> {
    List<Book>findAllByOrderByTitleAsc();
    
 // タイトル、または著者名にキーワードが含まれるものを検索する命令（大文字小文字を区別しない）
    List<Book> findByTitleContainingIgnoreCaseOrAuthorContainingIgnoreCaseOrderByTitleAsc(String titleKeyword, String authorKeyword);
}
