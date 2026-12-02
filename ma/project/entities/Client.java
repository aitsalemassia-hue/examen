package ma.project.entities;

public class Client implements Identifiable {
	private int id;
	private static int comp=0;
	private int nom;
	private String email;
	private String telephone;

	public Client( int nom, String email, String telephone) {
		super();
		this.id =++comp;
		this.nom = nom;
		this.email = email;
		this.telephone = telephone;
	}

	@Override
	public String toString() {
		return "Client [id=" + id + ", nom=" + nom + ", email=" + email + ", telephone=" + telephone + "]";
	}

	

	public int getNom() {
		return nom;
	}

	public void setNom(int nom) {
		this.nom = nom;
	}

	public String getEmail() {
		return email;
	}

	public void setEmail(String email) {
		this.email = email;
	}

	public String getTelephone() {
		return telephone;
	}

	public void setTelephone(String telephone) {
		this.telephone = telephone;
	}

	@Override
	public int getId() {
		// TODO Auto-generated method stub
		return 0;
	}

	@Override
	public void setId(int id) {
		// TODO Auto-generated method stub
		
	}

}
