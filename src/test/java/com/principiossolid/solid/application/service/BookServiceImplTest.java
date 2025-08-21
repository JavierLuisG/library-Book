package com.principiossolid.solid.application.service;

import com.principiossolid.solid.application.exception.ResourceNotFoundException;
import com.principiossolid.solid.domain.model.Book;
import com.principiossolid.solid.infrastructure.persistence.repository.shared.IBookRepository;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.MockitoAnnotations;

import java.time.LocalDate;
import java.util.*;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.Mockito.*;

class BookServiceImplTest {
  @InjectMocks
  private BookServiceImpl bookService;
  @Mock
  private IBookRepository bookRepository;
  private Book book;

  @BeforeEach
  public void setUp() {
    MockitoAnnotations.openMocks(this);
    book = Book.builder()
        .id(UUID.randomUUID())
        .title("The lord of the rings")
        .author("J.R.Tolkin")
        .isbn("1234567890")
        .publishedDate(LocalDate.now())
        .build();
  }

  @Test
  @DisplayName("Should create a new book")
  public void shouldPostBook() {
    Book created = Book.builder()
        .title("The lord of the rings")
        .author("J.R.Tolkin")
        .isbn("1234567890")
        .publishedDate(LocalDate.now())
        .build();
    when(bookRepository.save(any(Book.class))).thenReturn(created);
    Book result = bookService.create(created);
    assertEquals("1234567890", result.getIsbn());
    verify(bookRepository).save(created);
  }

  @Test
  @DisplayName("Should return a book by ID")
  public void shouldGetBookById() {
    UUID id = book.getId();
    when(bookRepository.findById(id)).thenReturn(Optional.of(book));
    Book found = bookService.getById(id);
    assertEquals(book.getTitle(), found.getTitle());
    verify(bookRepository).findById(id);
  }

  @Test
  @DisplayName("Should throw if book not found by ID")
  public void shouldThrowIfBookNotFoundById() {
    UUID id = UUID.randomUUID();
    when(bookRepository.findById(id)).thenReturn(Optional.empty());
    assertThrows(ResourceNotFoundException.class, () -> bookService.getById(id));
  }

  @Test
  @DisplayName("Should return all books")
  public void shouldGetAllBooks() {
    when(bookRepository.findAll()).thenReturn(List.of(book));
    List<Book> bookList = bookService.getAllBooks();
    assertEquals(1, bookList.size());
    verify(bookRepository).findAll();
  }

  @Test
  @DisplayName("Should patch a book")
  public void shouldPatchBookById() {
    UUID id = book.getId();
    Book patch = Book.builder()
        .author("Gabriel Garcia")
        .title("Cien años de soledad")
        .build();
    when(bookRepository.findById(id)).thenReturn(Optional.of(book));
    when(bookRepository.save(any(Book.class))).thenReturn(book);
    Map<String, Object> fields = new HashMap<>();
    fields.put("author", patch.getAuthor());
    Book result = bookService.patch(id, fields);
    assertNotNull(result.getTitle());
    assertEquals(patch.getAuthor(), result.getAuthor());
    verify(bookRepository).save(argThat(book -> book.getAuthor().equals(patch.getAuthor())));
  }

  @Test
  @DisplayName("Should throw if book not found on patch")
  public void shouldThrowIfBookNotFoundOnPatch() {
    UUID id = UUID.randomUUID();
    Book patch = Book.builder()
        .author("Gabriel Garcia")
        .build();
    when(bookRepository.findById(id)).thenReturn(Optional.empty());
    Map<String, Object> fields = new HashMap<>();
    fields.put("author", patch.getAuthor());
    assertThrows(ResourceNotFoundException.class, () -> bookService.patch(id, fields));
  }

  @Test
  @DisplayName("Should update a book")
  public void shouldUpdateBookById() {
    UUID id = book.getId();
    Book update = Book.builder()
        .author("Gabriel Garcia")
        .title("Cien años de soledad")
        .build();
    when(bookRepository.findById(id)).thenReturn(Optional.of(book));
    when(bookRepository.save(any(Book.class))).thenReturn(update);
    Book result = bookService.update(id, update);
    assertEquals(update.getAuthor(), result.getAuthor());
    assertNull(result.getPublishedDate());
    verify(bookRepository).save(any(Book.class));
  }

  @Test
  @DisplayName("Should throw if book not found on update")
  public void shouldThrowIfBookNotFoundOnUpdate() {
    UUID id = UUID.randomUUID();
    Book update = Book.builder().build();
    assertThrows(ResourceNotFoundException.class, () -> bookService.update(id, update));
  }

//  @Test
//  @DisplayName("Should throw if book object is null on update")
//  public void shouldThrowIfBookIsNullOnUpdate() {
//    UUID id = UUID.randomUUID();
//    assertThrows(BadRequestException.class, () -> bookService.update(id, null));
//  }

  @Test
  @DisplayName("Should delete a book by ID")
  public void shouldDeleteBookById() {
    UUID id = book.getId();
    when(bookRepository.findById(id)).thenReturn(Optional.of(book));
    bookService.delete(id);
    verify(bookRepository).deleteById(id);
  }

  @Test
  @DisplayName("Should throw if book not found on delete")
  public void shouldThrowIfBookNotFoundOnDelete() {
    UUID id = UUID.randomUUID();
    when(bookRepository.findById(id)).thenReturn(Optional.empty());
    assertThrows(ResourceNotFoundException.class, () -> bookService.delete(id));
  }
}