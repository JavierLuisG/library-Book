package com.principiossolid.solid.application.usecase;

import com.principiossolid.solid.domain.model.Book;

import java.util.Map;
import java.util.UUID;

public interface IPatchBookUseCase {
  Book patch(UUID id, Map<String, Object> fields);
}
