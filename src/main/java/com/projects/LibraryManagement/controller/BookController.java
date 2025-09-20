package com.projects.LibraryManagement.controller;

import java.net.URI;
import java.util.HashMap;
import java.util.Map;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Page;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PatchMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;
import org.springframework.web.servlet.support.ServletUriComponentsBuilder;

import com.projects.LibraryManagement.model.Book;
import com.projects.LibraryManagement.service.BookService;

@RestController
@RequestMapping("/api/v1/books")
public class BookController {

	@Autowired
	BookService bookService;

	@GetMapping
	public ResponseEntity<Map<String, Object>> getAllBooks(@RequestParam(defaultValue = "0") int page,
			@RequestParam(defaultValue = "10") int size, @RequestParam(defaultValue = "name") String sortBy, @RequestParam(defaultValue = "asc") String sortOrder) {
		Page<Book> bookPage = bookService.getAllBooks(page, size, sortBy, sortOrder);

		Map<String, Object> response = new HashMap<>();
		response.put("books", bookPage.getContent());
		response.put("currentPage", bookPage.getNumber());
		response.put("totalItems", bookPage.getTotalElements());
		response.put("totalPages", bookPage.getTotalPages());

		return ResponseEntity.ok(response);
	}

	@GetMapping("/{id}")
	public ResponseEntity<Book> getBookById(@PathVariable Long id) {
		Book book = bookService.getBookById(id);
		return ResponseEntity.ok(book);
	}

	@PostMapping
	public ResponseEntity<Book> addBook(@RequestBody Book book) {
		Book saved = bookService.addBook(book);

		URI location = ServletUriComponentsBuilder.fromCurrentRequest().path("/{id}").buildAndExpand(saved.getId())
				.toUri();
		return ResponseEntity.created(location).body(saved);
		// return ResponseEntity.status(HttpStatus.CREATED).body(saved); //if Location
		// url is not needed
	}

	@PutMapping("/{id}")
	public ResponseEntity<Book> updateBook(@PathVariable Long id, @RequestBody Book book) {
		Book updated = bookService.updateBook(id, book);
		return ResponseEntity.ok(updated);
	}

	@PatchMapping("/{id}")
	public ResponseEntity<Book> partiallyUpdateBook(@PathVariable Long id, @RequestBody Book book) {
		Book updated = bookService.partiallyUpdateBook(id, book);
		return ResponseEntity.ok(updated);
	}

	@DeleteMapping("/{id}")
	public ResponseEntity<Void> deleteBook(@PathVariable Long id) {
		bookService.deleteBook(id);
		return ResponseEntity.noContent().build();
	}

}
