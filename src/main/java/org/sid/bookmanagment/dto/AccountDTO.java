package org.sid.bookmanagment.dto;

import lombok.Data;
import org.sid.bookmanagment.models.Book;

import javax.management.relation.Role;
import java.util.ArrayList;
import java.util.List;
@Data
public class AccountDTO {

    private Long id;

    private String email;


    private String firstName;

    private String lastName;

    private  String password;


    private Role role;

    private List<Book> books=new ArrayList<>();
}
