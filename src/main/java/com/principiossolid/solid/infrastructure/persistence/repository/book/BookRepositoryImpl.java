package com.principiossolid.solid.infrastructure.persistence.repository.book;

import com.principiossolid.solid.domain.model.Book;
import com.principiossolid.solid.infrastructure.persistence.mapper.BookMapper;
import com.principiossolid.solid.infrastructure.persistence.repository.shared.IBookRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.Optional;
import java.util.UUID;
import java.util.stream.Collectors;

@Repository
@RequiredArgsConstructor
public class BookRepositoryImpl implements IBookRepository {
  private final IJpaBookRepository jpaBookRepository;

  @Override
  public Book save(Book book) {
    return BookMapper.toModel(jpaBookRepository.save(BookMapper.toEntity(book)));
  }

  @Override
  public Optional<Book> findById(UUID id) {
    return jpaBookRepository.findById(id).map(BookMapper::toModel);
  }

  @Override
  public List<Book> findAll() {
    return jpaBookRepository.findAll().stream().map(BookMapper::toModel).collect(Collectors.toList());
  }

  @Override
  public void deleteById(UUID id) {
    jpaBookRepository.deleteById(id);
  }
}
