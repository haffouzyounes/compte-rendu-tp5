package TP5;

public class Peripherique extends Article{
	String technologieDeConnexion;
	String interfaceAvecOrdinateur;
	public Peripherique(String technologieDeConnexion,String interfaceAvecOrdinateur,String nom,double prix) {
		super(nom,prix);
		this.interfaceAvecOrdinateur=interfaceAvecOrdinateur;
		this.technologieDeConnexion=technologieDeConnexion;
	}
	public String getTechnologieDeConnexion() {
		return technologieDeConnexion;
	}
	public void setTechnologieDeConnexion(String technologieDeConnexion) {
		this.technologieDeConnexion = technologieDeConnexion;
	}
	public String getInterfaceAvecOrdinateur() {
		return interfaceAvecOrdinateur;
	}
	public void setInterfaceAvecOrdinateur(String interfaceAvecOrdinateur) {
		this.interfaceAvecOrdinateur = interfaceAvecOrdinateur;
	}
	@Override
	public String toString() {
		return "Peripherique [technologieDeConnexion=" + technologieDeConnexion + ", interfaceAvecOrdinateur="
				+ interfaceAvecOrdinateur + "]";
	}
}
