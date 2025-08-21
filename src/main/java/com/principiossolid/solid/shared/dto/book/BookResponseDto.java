package com.principiossolid.solid.shared.dto.book;

import lombok.*;

import java.time.LocalDate;
import java.util.UUID;

@NoArgsConstructor
@AllArgsConstructor
@Getter
@Setter
@Builder
public class BookResponseDto {
  private UUID id;
  private String title;
  private String author;
  private String isbn;
  private LocalDate publishedDate;
}
