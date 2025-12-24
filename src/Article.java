
public class Article {
private String nom;
private double prix;
public Article(String nom, double prix) {
	this.nom = nom;
	this.prix = prix;
}
public String toString() {
	return "Article [nom=" + nom + ", prix=" + prix + "]";
}
public double getPrix() {
	return prix;
}
}
