package org.sid.bookmanagment.models;


import jakarta.persistence.*;
import lombok.Data;

@Data
@Entity
@Table(name="BookDetails")
public class BookDetails {
    @Id @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Integer id;

    @Column
    private String text;


    @OneToOne(mappedBy = "details")
    private Book book;
}
