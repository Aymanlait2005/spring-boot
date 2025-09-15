package bibliotheque.gestion_bibliotheque.requests;

import java.util.List;

public class AuthorRequest {
	private String nom;
	private List<bookRequest> books;
	public String getNom() {
		return nom;
	}
	public void setNom(String nom) {
		this.nom = nom;
	}
	public List<bookRequest> getBooks() {
		return books;
	}
	public void setBooks(List<bookRequest> books) {
		this.books = books;
	}
	
}
