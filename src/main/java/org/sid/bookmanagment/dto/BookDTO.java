package org.sid.bookmanagment.dto;

import jakarta.persistence.*;
import jakarta.validation.constraints.*;
import org.sid.bookmanagment.models.*;

import java.util.ArrayList;
import java.util.HashSet;
import java.util.List;
import java.util.Set;

public class BookDTO {
    private Integer id;
    private String title;
    private String isbn;
    private double price;
    private int quantity;
    private Author author;
    private Set<Tag> tags=new HashSet<>();
    private Set<Publisher>publishers =new HashSet<>();
    private BookDetails details;
    private Set<Catigorie>bookCatigories=new HashSet<>();
    private List<Account> buyers=new ArrayList<>();
}
