package com.principiossolid.solid.shared.mapper;

import com.principiossolid.solid.domain.model.Book;
import com.principiossolid.solid.shared.dto.book.BookRequestDto;
import com.principiossolid.solid.shared.dto.book.BookResponseDto;

public final class BookDtoMapper {
  public static Book toModel(BookRequestDto requestDto) {
    return Book.builder()
        .title(requestDto.getTitle())
        .author(requestDto.getAuthor())
        .isbn(requestDto.getIsbn())
        .publishedDate(requestDto.getPublishedDate())
        .build();
  }

  public static BookResponseDto toDto(Book book) {
    return BookResponseDto.builder()
        .id(book.getId())
        .title(book.getTitle())
        .author(book.getAuthor())
        .isbn(book.getIsbn())
        .publishedDate(book.getPublishedDate())
        .build();
  }
}
