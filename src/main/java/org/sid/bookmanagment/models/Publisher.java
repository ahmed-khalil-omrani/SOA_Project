package org.sid.bookmanagment.models;


import jakarta.persistence.*;
import lombok.Data;

import java.util.List;

@Data
@Entity
@Table(name="Publisher")
public class Publisher {
    @Id @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Integer id;

    @Column(nullable = false)
    private String name;

    @Column
    private String address;
    @ManyToMany(mappedBy = "publishers")
    private List<Book>books;

}
