package bibliotheque.gestion_bibliotheque.responses;

import java.util.List;


public class AuthorResponse {
	private String nom;
	private List<BookResponse> books;
	public String getNom() {
		return nom;
	}
	public void setNom(String nom) {
		this.nom = nom;
	}
	public List<BookResponse> getBooks() {
		return books;
	}
	public void setBooks(List<BookResponse> books) {
		this.books = books;
	}
	
}
