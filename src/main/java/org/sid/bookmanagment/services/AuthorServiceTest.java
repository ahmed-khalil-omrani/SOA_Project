package org.sid.bookmanagment.services;

import org.sid.bookmanagment.dto.CreateAuthorRequest;
import org.sid.bookmanagment.models.Author;
import org.sid.bookmanagment.repository.AuthorRepository;
import org.springframework.stereotype.Service;

@Service
public class AuthorServiceTest {
    private AuthorRepository authrep;
    public AuthorServiceTest(AuthorRepository authrep) {
        this.authrep = authrep;
    }

    public void saveAuthor(CreateAuthorRequest req){
        Author author=new Author();
        author.setName(req.getName());
        author.setEmail(req.getEmail());
        authrep.save(author);


    }
}
