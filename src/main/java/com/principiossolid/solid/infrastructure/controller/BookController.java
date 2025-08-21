package com.principiossolid.solid.infrastructure.controller;

import com.principiossolid.solid.application.service.BookServiceImpl;
import com.principiossolid.solid.shared.dto.MessageResponseDto;
import com.principiossolid.solid.shared.dto.book.BookRequestDto;
import com.principiossolid.solid.shared.dto.book.BookResponseDto;
import com.principiossolid.solid.shared.mapper.BookDtoMapper;
import com.principiossolid.solid.shared.utilities.ValidatorUtil;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.Map;
import java.util.UUID;

@RestController
@RequiredArgsConstructor
@RequestMapping("/api/books")
public class BookController {
  private final BookServiceImpl bookService;

  @PostMapping
  public ResponseEntity<BookResponseDto> post(@RequestBody @Valid BookRequestDto requestDto) {
    ValidatorUtil.objectValidator(requestDto);
    BookResponseDto responseDto = BookDtoMapper.toDto(bookService.create(BookDtoMapper.toModel(requestDto)));
    return ResponseEntity.status(HttpStatus.CREATED).body(responseDto);
  }

  @GetMapping("/{id}")
  public ResponseEntity<BookResponseDto> getById(@PathVariable UUID id) {
    ValidatorUtil.idValidator(id);
    BookResponseDto responseDto = BookDtoMapper.toDto(bookService.getById(id));
    return ResponseEntity.ok(responseDto);
  }

  @GetMapping
  public ResponseEntity<List<BookResponseDto>> getAll() {
    List<BookResponseDto> bookResponseDtoList = bookService.getAllBooks().stream().map(BookDtoMapper::toDto).toList();
    return ResponseEntity.ok(bookResponseDtoList);
  }

  @PatchMapping("/{id}")
  public ResponseEntity<BookResponseDto> patch(@PathVariable UUID id, @RequestBody Map<String, Object> fields) {
    ValidatorUtil.idValidator(id);
    BookResponseDto responseDto = BookDtoMapper.toDto(bookService.patch(id, fields));
    return ResponseEntity.ok(responseDto);
  }

  @PutMapping("/{id}")
  public ResponseEntity<BookResponseDto> put(@PathVariable UUID id, @RequestBody @Valid BookRequestDto requestDto) {
    ValidatorUtil.idValidator(id);
    ValidatorUtil.objectValidator(requestDto);
    BookResponseDto responseDto = BookDtoMapper.toDto(bookService.update(id, BookDtoMapper.toModel(requestDto)));
    return ResponseEntity.ok(responseDto);
  }

  @DeleteMapping("/{id}")
  public ResponseEntity<MessageResponseDto> delete(@PathVariable UUID id) {
    ValidatorUtil.idValidator(id);
    bookService.delete(id);
    return ResponseEntity.ok(new MessageResponseDto("Book successfully deleted with ID: " + id));
  }
}
