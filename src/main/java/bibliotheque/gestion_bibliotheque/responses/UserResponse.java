package bibliotheque.gestion_bibliotheque.responses;

import java.util.List;


public class UserResponse {
	private String nom;
	private String email;
    private String role;
	private List<LoanResponse> loans;
	public String getNom() {
		return nom;
	}
	public void setNom(String nom) {
		this.nom = nom;
	}
	public String getEmail() {
		return email;
	}
	public void setEmail(String email) {
		this.email = email;
	}
	public String getRole() {
		return role;
	}
	public void setRole(String role) {
		this.role = role;
	}
	public List<LoanResponse> getLoans() {
		return loans;
	}
	public void setLoans(List<LoanResponse> loans) {
		this.loans = loans;
	}
	
}
