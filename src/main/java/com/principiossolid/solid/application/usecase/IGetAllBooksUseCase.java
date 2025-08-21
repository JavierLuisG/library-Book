package com.principiossolid.solid.application.usecase;

import com.principiossolid.solid.domain.model.Book;

import java.util.List;

public interface IGetAllBooksUseCase {
  List<Book> getAllBooks();
}
