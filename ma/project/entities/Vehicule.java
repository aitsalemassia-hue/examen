package ma.project.entities;

public  abstract class Vehicule {
	protected int id;
	protected static int comp;
	protected String immatriculation;
	protected String marque;
	protected double tarifJournalier;
	protected boolean disponible;
	
	
	
	
	public Vehicule( String immatriculation, String marque, double tarifJournalier, boolean disponible) {
		super();
		this.id = ++comp;
		this.immatriculation = immatriculation;
		this.marque = marque;
		this.tarifJournalier = tarifJournalier;
		this.disponible = disponible;
	}




	public abstract double calculerCout(int nbJours) ;
		
	
	public void afficherDetails() {
		System.out.println("Vehicule [id=" + id + ", immatriculation=" + immatriculation + ", marque=" + marque
				+ ", tarifJournalier=" + tarifJournalier + ", disponible=" + disponible + "]");
		
	}




	public int getId() {
		return id;
	}




	public void setId(int id) {
		this.id = id;
	}




	public String getImmatriculation() {
		return immatriculation;
	}




	public void setImmatriculation(String immatriculation) {
		this.immatriculation = immatriculation;
	}




	public String getMarque() {
		return marque;
	}




	public void setMarque(String marque) {
		this.marque = marque;
	}




	public double getTarifJournalier() {
		return tarifJournalier;
	}




	public void setTarifJournalier(double tarifJournalier) {
		this.tarifJournalier = tarifJournalier;
	}




	public boolean isDisponible() {
		return disponible;
	}




	public void setDisponible(boolean disponible) {
		this.disponible = disponible;
	}




	@Override
	public String toString() {
		return "Vehicule [id=" + id + ", immatriculation=" + immatriculation + ", marque=" + marque
				+ ", tarifJournalier=" + tarifJournalier + ", disponible=" + disponible + "]";
	}




	
	
	
	
	

}
