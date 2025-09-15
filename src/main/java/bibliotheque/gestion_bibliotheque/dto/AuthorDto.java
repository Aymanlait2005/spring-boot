package bibliotheque.gestion_bibliotheque.dto;

import java.util.List;

public class AuthorDto {
	private Long id;
	private String nom;
	private List<BookDto> books;
	public Long getId() {
		return id;
	}
	public void setId(Long id) {
		this.id = id;
	}
	public String getNom() {
		return nom;
	}
	public void setNom(String nom) {
		this.nom = nom;
	}
	public List<BookDto> getBooks() {
		return books;
	}
	public void setBooks(List<BookDto> books) {
		this.books = books;
	}
	
	
}
