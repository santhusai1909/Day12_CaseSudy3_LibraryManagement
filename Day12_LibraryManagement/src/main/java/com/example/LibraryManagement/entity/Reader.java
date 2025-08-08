package com.example.LibraryManagement.entity;

import java.util.List;

import jakarta.persistence.*;

@Entity
@Table(name="readers")
public class Reader {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;
    
    private String name;
    private String email;
    
    @OneToMany(mappedBy = "reader")
    private List<Book> borrowedBooks;
    
    public Reader() {
		// TODO Auto-generated constructor stub
	}

	public Reader(Long id, String name, String email, List<Book> borrowedBooks) {
		this.id = id;
		this.name = name;
		this.email = email;
		this.borrowedBooks = borrowedBooks;
	}

	public Long getId() {
		return id;
	}

	public void setId(Long id) {
		this.id = id;
	}

	public String getName() {
		return name;
	}

	public void setName(String name) {
		this.name = name;
	}

	public String getEmail() {
		return email;
	}

	public void setEmail(String email) {
		this.email = email;
	}

	public List<Book> getBorrowedBooks() {
		return borrowedBooks;
	}

	public void setBorrowedBooks(List<Book> borrowedBooks) {
		this.borrowedBooks = borrowedBooks;
	}
    
    
}

