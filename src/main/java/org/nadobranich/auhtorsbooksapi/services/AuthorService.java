package org.nadobranich.auhtorsbooksapi.services;

import org.nadobranich.auhtorsbooksapi.domain.entities.AuthorEntity;
import org.nadobranich.auhtorsbooksapi.repositories.AuthorRepository;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;
import java.util.stream.Collectors;
import java.util.stream.StreamSupport;

@Service
public class AuthorService {

    private AuthorRepository authorRepository;

    public AuthorService(AuthorRepository authorRepository) {
        this.authorRepository = authorRepository;
    }

    public AuthorEntity save(AuthorEntity authorEntity) {
        return authorRepository.save(authorEntity);
    }

    public List<AuthorEntity> findAll() {
        return StreamSupport.stream(authorRepository.findAll().spliterator(), false)
                .collect(Collectors.toList());
    }

    public Optional<AuthorEntity> findOne(Long id) {
        return authorRepository.findById(id);
    }

    public boolean isExists(Long id) {
        return authorRepository.existsById(id);
    }

    public AuthorEntity partialUpdate(Long id, AuthorEntity authorEntity) {
        authorEntity.setId(id);
        return authorRepository.findById(id).map(existingAuthor -> {
            Optional.ofNullable(authorEntity.getName()).ifPresent(existingAuthor::setName);
            Optional.ofNullable(authorEntity.getAge()).ifPresent(existingAuthor::setAge);

            return authorRepository.save(existingAuthor);
        }).orElseThrow(()->new RuntimeException("Author does not exist"));
    }

    public void delete(Long id) {
        authorRepository.deleteById(id);
    }


}
