package bibliotheque.gestion_bibliotheque.dto;

import java.util.List;



public class BookDto {
	private Long id;
	private String titre;
	private String categorie;
	private boolean disponibilite;
    private AuthorDto auteur;
    private List<LoanDto> loans;
	public Long getId() {
		return id;
	}
	public void setId(Long id) {
		this.id = id;
	}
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
	public AuthorDto getAuteur() {
		return auteur;
	}
	public void setAuteur(AuthorDto auteur) {
		this.auteur = auteur;
	}
	public List<LoanDto> getLoans() {
		return loans;
	}
	public void setLoans(List<LoanDto> loans) {
		this.loans = loans;
	}
    
    
}
