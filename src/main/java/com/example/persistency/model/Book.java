package com.example.persistency.model;

import jakarta.persistence.*;
import jakarta.validation.constraints.NotBlank;
import java.util.ArrayList;
import java.util.List;

@Entity
@Table(name = "books")
public class Book {


    @Id
    @GeneratedValue
    private Long id;

    @NotBlank
    private String bookName;

    @NotBlank
    private String authorName;

    @NotBlank
    private String isbn;

    private double price;  // price should NOT have @NotBlank, it's for strings only

    private int copies;

    // Inverse side of ManyToMany (mappedBy = "cart" refers to Account.cart)
    @ManyToMany(mappedBy = "cart")
    private List<Account> accounts = new ArrayList<>();

    public Book() {
        super();
    }

    public Book(Long id, String bookName, String authorName, String isbn, double price) {
        this.id = id;
        this.bookName = bookName;
        this.authorName = authorName;
        this.isbn = isbn;
        this.price = price;
        this.copies = 0;
    }

    // Getters and setters

    public Long getId() { return id; }

    public String getBookName() { return bookName; }
    public void setBookName(String bookName) { this.bookName = bookName; }

    public String getAuthorName() { return authorName; }
    public void setAuthorName(String authorName) { this.authorName = authorName; }

    public String getIsbn() { return isbn; }
    public void setIsbn(String isbn) { this.isbn = isbn; }

    public double getPrice() { return price; }
    public void setPrice(double price) { this.price = price; }

    public int getCopies() { return copies; }
    public void setCopies(int copies) { this.copies = copies; }

    public List<Account> getAccounts() { return accounts; }
    public void setAccounts(List<Account> accounts) { this.accounts = accounts; }
}
