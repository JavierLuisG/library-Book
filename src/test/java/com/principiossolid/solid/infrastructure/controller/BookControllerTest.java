package com.principiossolid.solid.infrastructure.controller;

import com.fasterxml.jackson.databind.ObjectMapper;
import com.principiossolid.solid.application.service.BookServiceImpl;
import com.principiossolid.solid.domain.model.Book;
import com.principiossolid.solid.shared.dto.MessageResponseDto;
import com.principiossolid.solid.shared.dto.book.BookRequestDto;
import com.principiossolid.solid.shared.dto.book.BookResponseDto;
import com.principiossolid.solid.shared.mapper.BookDtoMapper;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.autoconfigure.web.servlet.AutoConfigureMockMvc;
import org.springframework.boot.test.autoconfigure.web.servlet.WebMvcTest;
import org.springframework.boot.test.mock.mockito.*;
import org.springframework.http.MediaType;
import org.springframework.test.web.servlet.MockMvc;

import java.time.LocalDate;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.UUID;

import static org.mockito.ArgumentMatchers.any;
import static org.mockito.ArgumentMatchers.eq;
import static org.mockito.Mockito.when;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.post;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.get;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.patch;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.put;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.delete;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.content;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.status;

@WebMvcTest(BookController.class)
@AutoConfigureMockMvc
class BookControllerTest {
  @Autowired
  private MockMvc mockMvc;
  @Autowired
  private ObjectMapper objectMapper;
  @MockBean
  private BookServiceImpl bookService;
  private UUID id;
  private Book book;
  private BookRequestDto bookRequestDto;
  private BookResponseDto bookResponseDto;

  @BeforeEach
  void setUp() {
    id = UUID.randomUUID();
    book = Book.builder()
        .id(id)
        .title("The lord of the rings")
        .author("J.R.Tolkin")
        .isbn("1234567890")
        .publishedDate(LocalDate.now())
        .build();
    bookRequestDto = BookRequestDto.builder()
        .title("The lord of the rings")
        .author("J.R.Tolkin")
        .isbn("1234567890")
        .publishedDate(LocalDate.now())
        .build();
    bookResponseDto = BookDtoMapper.toDto(book);
  }

  @Test
  @DisplayName("Should return 201 CREATED when a book is successfully created")
  void shouldPostBook() throws Exception {
    when(bookService.create(any(Book.class))).thenReturn(book);
    mockMvc.perform(post("/api/books")
            .contentType(MediaType.APPLICATION_JSON)
            .content(objectMapper.writeValueAsString(bookRequestDto)))
        .andExpect(status().isCreated())
        .andExpect(content().json(objectMapper.writeValueAsString(bookResponseDto)));
  }

  @Test
  @DisplayName("Should return 200 OK and the book when found by ID")
  void shouldGetBookById() throws Exception {
    when(bookService.getById(id)).thenReturn(book);
    mockMvc.perform(get("/api/books/{id}", id)
            .contentType(MediaType.APPLICATION_JSON))
        .andExpect(status().isOk())
        .andExpect(content().json(objectMapper.writeValueAsString(bookResponseDto)));
  }

  @Test
  @DisplayName("Should return 200 OK and the list of all books")
  void shouldGetAllBooks() throws Exception {
    when(bookService.getAllBooks()).thenReturn(List.of(book));
    mockMvc.perform(get("/api/books")
            .contentType(MediaType.APPLICATION_JSON))
        .andExpect(status().isOk())
        .andExpect(content().json(objectMapper.writeValueAsString(List.of(bookResponseDto))));
  }

  @Test
  @DisplayName("Should return 200 OK and updated book when partial update is performed")
  void shouldPatchBookById() throws Exception {
    String newField = "Gabriel García Márquez";
    Map<String, Object> fields = new HashMap<>();
    fields.put("author", newField);
    book.setAuthor(newField);
    bookResponseDto.setAuthor(newField);
    when(bookService.patch(id, fields)).thenReturn(book);
    mockMvc.perform(patch("/api/books/{id}", id)
            .contentType(MediaType.APPLICATION_JSON)
            .content(objectMapper.writeValueAsString(fields)))
        .andExpect(status().isOk())
        .andExpect(content().json(objectMapper.writeValueAsString(bookResponseDto)));
  }

  @Test
  @DisplayName("Should return 200 OK and updated book when full update is performed")
  void shouldUpdateBookById() throws Exception {
    when(bookService.update(eq(id), any(Book.class))).thenReturn(book);
    mockMvc.perform(put("/api/books/{id}", id)
            .contentType(MediaType.APPLICATION_JSON)
            .content(objectMapper.writeValueAsString(bookRequestDto)))
        .andExpect(status().isOk())
        .andExpect(content().json(objectMapper.writeValueAsString(bookResponseDto)));
  }

  @Test
  @DisplayName("Should return 200 OK with confirmation message when book is deleted")
  void shouldDeleteBookById() throws Exception {
    String expectedMessage = "Book successfully deleted with ID: " + id;
    MessageResponseDto messageResponseDto = new MessageResponseDto(expectedMessage);
    mockMvc.perform(delete("/api/books/{id}", id))
        .andExpect(status().isOk())
        .andExpect(content().json(objectMapper.writeValueAsString(messageResponseDto)));
  }
}