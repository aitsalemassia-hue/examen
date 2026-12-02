package ma.project.entities;

public class Camion extends Vehicule{
	


	private double charge;
	
	
	


	public Camion(String immatriculation, String marque, double tarifJournalier, boolean disponible, double charge) {
		super(immatriculation, marque, tarifJournalier, disponible);
		this.charge = charge;
	}





	@Override
	public double calculerCout(int nbJours) {
		if (charge < 5) {
			return tarifJournalier * nbJours;
		} else {
			return (tarifJournalier+100) * nbJours;
		}
	}









	

}
