package com.principiossolid.solid.application.usecase;

import com.principiossolid.solid.domain.model.Book;

import java.util.UUID;

public interface IUpdateBookUseCase {
  Book update(UUID id, Book book);
}
