package ma.project.entities;

public class Moto extends Vehicule{
	
	private int cylindree;
	

	

	


	

	public Moto(String immatriculation, String marque, double tarifJournalier, boolean disponible, int cylindree) {
		super(immatriculation, marque, tarifJournalier, disponible);
		this.cylindree = cylindree;
	}









	@Override
	public double calculerCout(int nbJours) {
		if (cylindree < 500) {
			return tarifJournalier * nbJours;
		} else {
			return (tarifJournalier * nbJours )-30;
		}
	}










}
