package TechStoreTP5;

public class Personne {
	private String telephone;
	private String nom;
	private int age;
	public Personne(String nom,int age) {
		this.nom=nom;
		this.age=age;
	}
	public String getNom() {
		return nom;
	}
	public int getAge() {
		return age;
	}
	public String getTelephone() {
		return telephone;
	}
	@Override
	public String toString() {
		return "nom : " + nom + ", age : " + age;
	}
}
