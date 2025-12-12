package org.sid.bookmanagment.dto;

import jakarta.validation.constraints.NotBlank;
import lombok.Data;
import org.sid.bookmanagment.models.Book;

import java.util.List;

@Data
public class CreateAuthorRequest {
    @NotBlank
    private String name;
    @NotBlank
    private String email;
    private List<Book> books;
}
