package TP5;

public abstract class Ordinateur extends AppareilInformatique implements Garantissable{
	long disqueDur;
	String carteGraphique;
	public Ordinateur(int id,String nom,double prix,double resolutionEcran,String processeur,long ram,SystemeExploitation systemeExploitation,long disqueDur,String carteGraphique) {
		this.carteGraphique=carteGraphique;
		this.disqueDur=disqueDur;
		super(id,nom,prix,resolutionEcran,processeur,ram,systemeExploitation);
	}
	@Override
	public abstract int garantirAppareil();
}
