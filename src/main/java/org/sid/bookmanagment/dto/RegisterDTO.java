package org.sid.bookmanagment.dto;

import lombok.Data;

import org.sid.bookmanagment.enums.Role;
@Data
public class RegisterDTO {
    private String firstName;
    private String lastName;
    private String email;
    private String password;
    private Role role;
}
