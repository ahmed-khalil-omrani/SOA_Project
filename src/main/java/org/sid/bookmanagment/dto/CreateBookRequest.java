package org.sid.bookmanagment.dto;


import jakarta.validation.constraints.Max;
import jakarta.validation.constraints.Min;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import lombok.Data;

@Data
public class CreateBookRequest {
    @NotBlank
    private String title;
    private String category;

    private String isbn;
    @Min(1)
    private int quantity;
    @Max(900)
    private double price;
    @NotNull
    private  Long authorId;
}
