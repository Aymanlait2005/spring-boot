package bibliotheque.gestion_bibliotheque.requests;

import java.util.List;

public class UserRequest {
	private String nom;
	private String email;
	private String password;
    private String role;
	private List<LoanRequest> loans;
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
	public String getPassword() {
		return password;
	}
	public void setPassword(String password) {
		this.password = password;
	}
	public String getRole() {
		return role;
	}
	public void setRole(String role) {
		this.role = role;
	}
	public List<LoanRequest> getLoans() {
		return loans;
	}
	public void setLoans(List<LoanRequest> loans) {
		this.loans = loans;
	}
	
}
