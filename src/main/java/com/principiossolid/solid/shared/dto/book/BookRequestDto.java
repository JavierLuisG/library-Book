package com.principiossolid.solid.shared.dto.book;

import jakarta.validation.constraints.*;
import lombok.*;

import java.time.LocalDate;

@NoArgsConstructor
@AllArgsConstructor
@Getter
@Setter
@Builder
public class BookRequestDto {
  @NotBlank(message = "Title is required")
  @Size(min = 1, max = 100, message = "Title must be between 1 and 100 characters")
  private String title;
  @NotBlank(message = "Author is required")
  @Size(min = 1, max = 100, message = "Author name must be between 3 and 100 characters")
  private String author;
  @NotBlank(message = "ISBN is required")
  @Pattern(regexp = "^(97(8|9))?\\d{9}(\\d|X)$", message = "ISBN must be a valid 10 or 13-digit number")
  private String isbn;
  @NotNull(message = "Publish date is required")
  @PastOrPresent(message = "Publish date must be in the past or present")
  private LocalDate publishedDate;
}
