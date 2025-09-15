package bibliotheque.gestion_bibliotheque.responses;

import java.util.List;

public class BookResponse {
	private String titre;
	private String categorie;
	private boolean disponibilite;
    private AuthorResponse auteur;
    private List<LoanResponse> loans;
	public String getTitre() {
		return titre;
	}
	public void setTitre(String titre) {
		this.titre = titre;
	}
	public String getCategorie() {
		return categorie;
	}
	public void setCategorie(String categorie) {
		this.categorie = categorie;
	}
	public boolean isDisponibilite() {
		return disponibilite;
	}
	public void setDisponibilite(boolean disponibilite) {
		this.disponibilite = disponibilite;
	}
	public AuthorResponse getAuteur() {
		return auteur;
	}
	public void setAuteur(AuthorResponse auteur) {
		this.auteur = auteur;
	}
	public List<LoanResponse> getLoans() {
		return loans;
	}
	public void setLoans(List<LoanResponse> loans) {
		this.loans = loans;
	}
    
}
