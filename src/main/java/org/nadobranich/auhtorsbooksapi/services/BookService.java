package org.nadobranich.auhtorsbooksapi.services;

import org.nadobranich.auhtorsbooksapi.domain.entities.BookEntity;
import org.nadobranich.auhtorsbooksapi.repositories.BookRepository;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;
import java.util.stream.Collectors;
import java.util.stream.StreamSupport;

@Service
public class BookService{

    private BookRepository bookRepository;

    public BookService(BookRepository bookRepository) {
        this.bookRepository = bookRepository;
    }

    public BookEntity createUpdateBook(String isbn, BookEntity book) {
        book.setIsbn(isbn);
        return bookRepository.save(book);
    }

    public List<BookEntity> findAll() {
        return StreamSupport.stream(
                        bookRepository.findAll().spliterator(),
                        false)
                .collect(Collectors.toList());
    }

    public Page<BookEntity> findAll(Pageable pageable) {
        return bookRepository.findAll(pageable);
    }

    public Optional<BookEntity> findOne(String isbn) {
        return bookRepository.findById(isbn);
    }

    public boolean isExists(String isbn) {
        return bookRepository.existsById(isbn);
    }

    public BookEntity partialUpdate(String isbn, BookEntity bookEntity) {
        bookEntity.setIsbn(isbn);

        return bookRepository.findById(isbn).map(existingBook -> {
            Optional.ofNullable(bookEntity.getTitle()).ifPresent(existingBook::setTitle);
            return bookRepository.save(existingBook);
        }).orElseThrow(()-> new RuntimeException("Book does not exist"));
    }

    public void delete(String isbn) {
        bookRepository.deleteById(isbn);
    }
}
