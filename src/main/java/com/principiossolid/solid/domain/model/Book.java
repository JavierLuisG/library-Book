package com.principiossolid.solid.domain.model;

import lombok.*;

import java.time.LocalDate;
import java.util.UUID;

@NoArgsConstructor
@AllArgsConstructor
@Getter
@Setter
@Builder
@ToString
public class Book {
  private UUID id;
  private String title;
  private String author;
  private String isbn;
  private LocalDate publishedDate;
}
