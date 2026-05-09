package iuh.fit.edu.bookstore.controller;

import iuh.fit.edu.bookstore.entity.Book;
import iuh.fit.edu.bookstore.repository.BookRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;

@Controller
@RequestMapping("/admin")
@RequiredArgsConstructor
public class AdminController {

    private final BookRepository bookRepository;

    @GetMapping("/books")
    public String adminBooks(Model model){

        model.addAttribute(
                "books",
                bookRepository.findAll()
        );

        model.addAttribute("book", new Book());

        return "admin-books";
    }

    @PostMapping("/books/add")
    public String addBook(@ModelAttribute Book book){

        bookRepository.save(book);

        return "redirect:/admin/books";
    }

    @GetMapping("/books/delete/{id}")
    public String deleteBook(@PathVariable Long id){

        bookRepository.deleteById(id);

        return "redirect:/admin/books";
    }
}
