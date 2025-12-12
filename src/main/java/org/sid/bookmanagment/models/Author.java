package org.sid.bookmanagment.models;


import jakarta.persistence.*;
import lombok.Data;

import java.util.List;
@Data
@Entity
@Table(name="Author")
public class Author {
    @Id @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Integer id;


    /*@NotBlank*/
    @Column
    private String name;

    @Column
    /*@Pattern(regexp = "^[A-Za-z0-9._%+-]+@[A-Za-z0-9.-]+\\.[A-Za-z]{2,}$",message = "invalid email format")*/
    private String email;


    @OneToMany(mappedBy = "author")
    private List<Book> books;
}
