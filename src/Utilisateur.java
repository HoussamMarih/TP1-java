
public class Utilisateur {
private String nom;
private static int compteurUtilisateur=0;
public Utilisateur(String nom) {
	this.nom = nom;
	compteurUtilisateur++;
}
public static int getCompteurUtilisateur() {
	return compteurUtilisateur;
}
}
