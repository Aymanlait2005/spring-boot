package bibliotheque.gestion_bibliotheque.requests;

import java.time.LocalDate;

public class LoanRequest {
	private LocalDate dateEmprunt;
	private LocalDate dateRetour;
    private String statut;
    private UserRequest user;
    private bookRequest book;
	public LocalDate getDateEmprunt() {
		return dateEmprunt;
	}
	public void setDateEmprunt(LocalDate dateEmprunt) {
		this.dateEmprunt = dateEmprunt;
	}
	public LocalDate getDateRetour() {
		return dateRetour;
	}
	public void setDateRetour(LocalDate dateRetour) {
		this.dateRetour = dateRetour;
	}
	public String getStatut() {
		return statut;
	}
	public void setStatut(String statut) {
		this.statut = statut;
	}
	public UserRequest getUser() {
		return user;
	}
	public void setUser(UserRequest user) {
		this.user = user;
	}
	public bookRequest getBook() {
		return book;
	}
	public void setBook(bookRequest book) {
		this.book = book;
	}
    
    
}
