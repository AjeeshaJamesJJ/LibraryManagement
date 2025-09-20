package com.projects.LibraryManagement.service;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Sort;
import org.springframework.stereotype.Service;

import com.projects.LibraryManagement.exception.ResourceNotFoundException;
import com.projects.LibraryManagement.model.Book;
import com.projects.LibraryManagement.repository.BookRepository;

@Service
public class BookService {

	@Autowired
	BookRepository bookRepo;

	public Page<Book> getAllBooks(int page, int size, String sortBy, String sortOrder) {
		Sort.Direction direction = sortOrder.equalsIgnoreCase("asc") ? Sort.Direction.ASC : Sort.Direction.DESC;
		Pageable pageable = PageRequest.of(page, size, Sort.by(direction, sortBy));
		return bookRepo.findAll(pageable);
	}

	public Book addBook(Book book) {
		return bookRepo.save(book);
	}

	public Book getBookById(Long id) {
		return bookRepo.findById(id).orElseThrow(() -> new ResourceNotFoundException("Book not found with id " + id));
	}

	public Book updateBook(Long id, Book updateBook) {
		Book existingBook = bookRepo.findById(id)
				.orElseThrow(() -> new ResourceNotFoundException("Book not found with id " + id));
		existingBook.setName(updateBook.getName());
		existingBook.setAuthor(updateBook.getAuthor());
		existingBook.setAvailableCopies(updateBook.getAvailableCopies());
		existingBook.setIsbn(updateBook.getIsbn());
		existingBook.setStatus(updateBook.getStatus());

		bookRepo.save(existingBook);
		return existingBook;
	}

	public Book partiallyUpdateBook(Long id, Book partialUpdate) {
		Book existingBook = bookRepo.findById(id)
				.orElseThrow(() -> new ResourceNotFoundException("Book not found with id " + id));

		if (partialUpdate.getName() != null) {
			existingBook.setName(partialUpdate.getName());
		}

		if (partialUpdate.getAuthor() != null) {
			existingBook.setAuthor(partialUpdate.getAuthor());
		}

		if (partialUpdate.getIsbn() != null) {
			existingBook.setIsbn(partialUpdate.getIsbn());
		}

		if (partialUpdate.getAvailableCopies() != 0) {
			existingBook.setAvailableCopies(partialUpdate.getAvailableCopies());
		}

		if (partialUpdate.getStatus() != null) {
			existingBook.setStatus(partialUpdate.getStatus());
		}

		bookRepo.save(existingBook);
		return existingBook;
	}

	public void deleteBook(Long id) {
		if (!bookRepo.existsById(id)) {
			throw new ResourceNotFoundException("Book not found with id " + id);
		}
		bookRepo.deleteById(id);
	}

}
