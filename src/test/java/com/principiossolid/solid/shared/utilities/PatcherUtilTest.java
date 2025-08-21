package com.principiossolid.solid.shared.utilities;

import com.principiossolid.solid.domain.model.Book;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import java.time.LocalDate;
import java.util.HashMap;
import java.util.Map;
import java.util.UUID;

import static org.junit.jupiter.api.Assertions.*;

class PatcherUtilTest {
  private Book book;

  @BeforeEach
  void setUp() {
    book = Book.builder()
        .id(UUID.randomUUID())
        .title("The lord of the rings")
        .author("J.R.Tolkin")
        .isbn("asd123")
        .publishedDate(LocalDate.now())
        .build();
  }

  @Test
  void patch() {
    Book newData = Book.builder()
        .isbn("123asd")
        .publishedDate(LocalDate.of(2010, 10, 10))
        .build();
    Map<String, Object> fields = new HashMap<>();
    fields.put("isbn", newData.getIsbn());
    fields.put("publishedDate", newData.getPublishedDate());
    PatcherUtil.patch(book, fields);

    assertEquals("123asd", book.getIsbn());
    assertEquals(LocalDate.of(2010, 10, 10), book.getPublishedDate());
  }

  @Test
  void patchThrowInvalidField() {
    Map<String, Object> fields = Map.of("error", "123asd");
    assertThrows(IllegalArgumentException.class, () -> PatcherUtil.patch(book, fields));
  }

  @Test
  void patchThrowInvalidType() {
    Map<String, Object> fields = Map.of("isbn", 123);
    assertThrows(IllegalArgumentException.class, () -> PatcherUtil.patch(book, fields));
  }
}