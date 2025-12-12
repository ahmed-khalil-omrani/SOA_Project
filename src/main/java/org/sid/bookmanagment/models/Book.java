package org.sid.bookmanagment.models;

import jakarta.persistence.*;
import jakarta.validation.constraints.*;
import lombok.*;

import java.util.ArrayList;
import java.util.HashSet;
import java.util.List;
import java.util.Set;

@Data
@Entity
@Table(name="Books")

public class Book {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Integer id;


    @NotBlank
    @Column
    @Size(min=3,max=50,message = "the title must be 3-50 chars")
    private String title;


    @Column(unique = true)
    @Pattern(regexp = "^\\d{2}-\\d{3}-\\d{3}$",message = "the isbn must be in format xx-xxx-xxx")
    private String isbn;


    @DecimalMin(value ="0.0",message = "the price must be greater then 0")
    private double price;

    @Min(value=0,message = "Qunatity cnnot be nigative")
    private int quantity;


    @ManyToOne
    @JoinColumn(name="author_id")
    private Author author;

    @ManyToMany
    @JoinTable(
            name="book_tag",
            joinColumns = @JoinColumn(name="book_id"),
            inverseJoinColumns=@JoinColumn(name="tag_id")
    )
    private Set<Tag> tags=new HashSet<>();

    @ManyToMany
    @JoinTable(
            name="book_publisher",
            joinColumns=@JoinColumn(name="book_id"),
            inverseJoinColumns=@JoinColumn(name="publisher_id")
    )
    private Set<Publisher>publishers =new HashSet<>();

    @OneToOne(cascade = CascadeType.ALL,fetch = FetchType.EAGER)
    @JoinColumn(name="details_id" )
    private BookDetails details;
    private String catiegorie;



}
