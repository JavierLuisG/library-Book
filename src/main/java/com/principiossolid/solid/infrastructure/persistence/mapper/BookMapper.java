package com.principiossolid.solid.infrastructure.persistence.mapper;

import com.principiossolid.solid.domain.model.Book;
import com.principiossolid.solid.infrastructure.persistence.entity.BookEntity;

public final class BookMapper {
  public static Book toModel(BookEntity entity) {
    return Book.builder()
        .id(entity.getId())
        .title(entity.getTitle())
        .author(entity.getAuthor())
        .isbn(entity.getIsbn())
        .publishedDate(entity.getPublishedDate())
        .build();
  }

  public static BookEntity toEntity(Book model) {
    return BookEntity.builder()
        .id(model.getId())
        .title(model.getTitle())
        .author(model.getAuthor())
        .isbn(model.getIsbn())
        .publishedDate(model.getPublishedDate())
        .build();
  }
}
