package iuh.fit.edu.bookstore.entity;

import jakarta.persistence.*;
import lombok.Data;

@Entity
@Table(name = "books")
@Data
public class Book {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private String title;

    private String author;

    private Double price;

    private Integer quantity;

    @Column(name = "cover_image")
    private String coverImage;
}
