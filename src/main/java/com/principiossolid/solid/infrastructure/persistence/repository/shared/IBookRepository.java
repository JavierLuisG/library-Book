package com.principiossolid.solid.infrastructure.persistence.repository.shared;

import com.principiossolid.solid.domain.model.Book;

import java.util.List;
import java.util.Optional;
import java.util.UUID;

public interface IBookRepository {
  Book save(Book book);
  Optional<Book> findById(UUID id);
  List<Book> findAll();
  void deleteById(UUID id);
}
