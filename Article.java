package TP5;

public class Article {
	private static int compteur=0;
	private int id=0;
	private String nom;
	private String reference;
	private Double prix;
	public Article(String nom,Double prix) {
		compteur++;
		this.id=compteur;
		this.reference=genererReference(nom);
		this.nom=nom;
		this.prix=prix;
	}
	public Article(int id,String nom,double prix) {
		this.id=id;
		this.nom=nom;
		this.prix=prix;
	}
	public int getId() {
		return id;
	}
	public String getReference() {
		return reference;
	}
	public String getNom() {
		return nom;
	}
	public Double getPrix() {
		return prix;
	}
	public void setReference(String reference) {
		this.reference=reference;
	}
	public void setNom(String nom) {
		this.nom=nom;
	}
	public void setPrix(Double prix) {
		this.prix=prix;
	}
	public void modifier(String nom) {
		this.nom=nom;
		this.reference=genererReference(nom);
	}
	 private String genererReference(String nom) {
	        String ref = "";
	        for (int i = 0; i < nom.length(); i++) {
	            if (i % 5 == 0 && nom.charAt(i) != ' ') {
	                ref = ref + nom.charAt(i);
	            }
	        }
	        ref = ref + id;
	        return ref;
	    }
	public void modifier(String nom,Double prix) {
		this.nom=nom;
		this.prix=prix;
		this.reference=genererReference(nom);
	}
	public String toString() {
		return "Article [id=" + id + ", nom=" + nom + ", reference=" + reference + ", prix=" + prix + "]";
	}
}
