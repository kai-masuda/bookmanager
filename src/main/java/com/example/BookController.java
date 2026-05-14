package com.example;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestParam;

@Controller
public class BookController {

    @Autowired
    private BookRepository repository;

    // 一覧表示
    @GetMapping("/books")
    public String listBooks(@RequestParam(required = false) String keyword, Model model) {
        List<Book> list;
        
        // 検索キーワードが入力されている場合
        if (keyword != null && !keyword.trim().isEmpty()) {
            // タイトルか著者名のどちらかにヒットするものを検索
            list = repository.findByTitleContainingIgnoreCaseOrAuthorContainingIgnoreCaseOrderByTitleAsc(keyword, keyword);
            model.addAttribute("keyword", keyword); // 検索ワードを画面に保持するため
        } else {
            // キーワードがない場合は全件取得
            list = repository.findAllByOrderByTitleAsc();
        }
        
        model.addAttribute("bookList", list);
        return "book-list";
    }

    // 書籍の新規登録
    @PostMapping("/add-book")
    public String addBook(@RequestParam String title, @RequestParam String author,
            @RequestParam(required = false) String seriesName) {
        repository.save(new Book(title, author, seriesName));
        return "redirect:/books";
    }

    // 書籍の削除
    @PostMapping("/delete-book")
    public String deleteBook(@RequestParam Long id) {
        repository.deleteById(id);
        return "redirect:/books";
    }

    // 既読・未読の切り替え
    @PostMapping("/toggle-read")
    public String toggleRead(@RequestParam Long id) {
        Book book = repository.findById(id).orElseThrow();
        book.setRead(!book.isRead());
        repository.save(book);
        return "redirect:/books";
    }

    // 所持・未所持の切り替え
    @PostMapping("/toggle-owned")
    public String toggleOwned(@RequestParam Long id) {
        Book book = repository.findById(id).orElseThrow();
        book.setOwned(!book.isOwned());
        repository.save(book);
        return "redirect:/books";
    }
}

