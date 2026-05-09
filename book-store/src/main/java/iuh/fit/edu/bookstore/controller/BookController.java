package iuh.fit.edu.bookstore.controller;

import iuh.fit.edu.bookstore.repository.BookRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestParam;

@Controller
@RequiredArgsConstructor
public class BookController {

    private final BookRepository bookRepository;

    @GetMapping("/books")
    public String books(Model model,
                        @RequestParam(required = false) String keyword) {

        if(keyword != null){

            model.addAttribute(
                    "books",
                    bookRepository.findByTitleContaining(keyword)
            );

        }else{

            model.addAttribute(
                    "books",
                    bookRepository.findAll()
            );
        }

        return "books";
    }
}
