package com.principiossolid.solid.infrastructure.persistence.entity;

import jakarta.persistence.*;
import lombok.*;

import java.time.LocalDate;
import java.util.UUID;

@Entity
@Table(name = "books")
@NoArgsConstructor
@AllArgsConstructor
@Getter
@Setter
@Builder
public class BookEntity {
  @Id
  @GeneratedValue
  private UUID id;
  private String title;
  private String author;
  @Column(unique = true)
  private String isbn;
  @Column(name = "published_date")
  private LocalDate publishedDate;
}
