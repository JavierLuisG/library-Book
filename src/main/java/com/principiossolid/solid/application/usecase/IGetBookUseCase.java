package com.principiossolid.solid.application.usecase;

import com.principiossolid.solid.domain.model.Book;

import java.util.UUID;

public interface IGetBookUseCase {
  Book getById(UUID id);
}
