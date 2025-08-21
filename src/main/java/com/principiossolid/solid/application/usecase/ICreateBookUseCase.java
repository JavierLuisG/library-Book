package com.principiossolid.solid.application.usecase;

import com.principiossolid.solid.domain.model.Book;

public interface ICreateBookUseCase {
  Book create(Book book);
}
