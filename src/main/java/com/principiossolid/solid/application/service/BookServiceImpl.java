package com.principiossolid.solid.application.service;

import com.principiossolid.solid.application.exception.ResourceNotFoundException;
import com.principiossolid.solid.application.usecase.*;
import com.principiossolid.solid.domain.model.Book;
import com.principiossolid.solid.infrastructure.persistence.repository.shared.IBookRepository;
import com.principiossolid.solid.shared.utilities.PatcherUtil;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Map;
import java.util.UUID;

@Service
@RequiredArgsConstructor
public class BookServiceImpl implements
    ICreateBookUseCase,
    IGetBookUseCase,
    IGetAllBooksUseCase,
    IUpdateBookUseCase,
    IDeleteBookUseCase,
    IPatchBookUseCase {
  private final IBookRepository bookRepository;

  @Override
  public Book create(Book book) {
    return bookRepository.save(book);
  }

  @Override
  public Book getById(UUID id) {
    return foundOrThrow(id);
  }

  @Override
  public List<Book> getAllBooks() {
    return bookRepository.findAll();
  }

  @Override
  public Book patch(UUID id, Map<String, Object> fields) {
    Book book = foundOrThrow(id);
    PatcherUtil.patch(book, fields);
    return bookRepository.save(book);
  }

  @Override
  public Book update(UUID id, Book book) {
    Book found = foundOrThrow(id);
    found.setTitle(book.getTitle());
    found.setAuthor(book.getAuthor());
    found.setIsbn(book.getIsbn());
    found.setPublishedDate(book.getPublishedDate());
    return bookRepository.save(found);
  }

  @Override
  public void delete(UUID id) {
    foundOrThrow(id);
    bookRepository.deleteById(id);
  }

  private Book foundOrThrow(UUID id) {
    return bookRepository.findById(id).orElseThrow(() ->
        new ResourceNotFoundException("The Book with ID '" + id + "' was not found")
    );
  }
}
