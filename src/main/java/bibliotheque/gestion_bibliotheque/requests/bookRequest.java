package bibliotheque.gestion_bibliotheque.requests;

import java.util.List;


public class bookRequest {
	private String titre;
	private String categorie;
	private boolean disponibilite;
    private AuthorRequest auteur;
    private List<LoanRequest> loans;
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
	public AuthorRequest getAuteur() {
		return auteur;
	}
	public void setAuteur(AuthorRequest auteur) {
		this.auteur = auteur;
	}
	public List<LoanRequest> getLoans() {
		return loans;
	}
	public void setLoans(List<LoanRequest> loans) {
		this.loans = loans;
	}
    
}
