package org.sid.bookmanagment.models;


import jakarta.persistence.*;
import lombok.Data;

import java.util.ArrayList;
import java.util.List;

@Entity
@Data
@Table(name="catigories")
public class Catigorie {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;
    @Column(unique = true)
    private String name;

    @ManyToMany(mappedBy = "bookCatigories",fetch = FetchType.EAGER)
    private List<Book> books=new ArrayList<>();


}
