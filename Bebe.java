package TechStoreTP5;

public class Bebe extends Personne{
	private boolean porteCouche;
	public Bebe(String nom,int age,Boolean porteCouche) {
		super(nom,age);
		this.porteCouche=porteCouche;
	}
	@Override
	public String toString() {
		return super.toString()+", porte une couche : "+porteCouche;
	}
}
