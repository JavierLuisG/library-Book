package com.principiossolid.solid.infrastructure.persistence.repository.book;

import com.principiossolid.solid.infrastructure.persistence.entity.BookEntity;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.UUID;

public interface IJpaBookRepository extends JpaRepository<BookEntity, UUID> {
}
