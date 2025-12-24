
public class Voiture {
private String marque;
private String modele;
private int annee;

public Voiture(String ma,String mo,int an) {
	this.marque=ma;
	this.modele=mo;
	this.annee=an;
}
public void afficherDetails() {
	System.out.println("Voiture:"+ marque +" "+modele+","+"Annee:"+annee);
}
public String getMarque() {
	return marque;
}
public void setMarque(String marque) {
	this.marque = marque;
}
public String getModele() {
	return modele;
}
public void setModele(String modele) {
	this.modele = modele;
}
public int getAnnee() {
	return annee;
}
public void setAnnee(int annee) {
	this.annee = annee;
}
}
