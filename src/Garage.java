
public class Garage {
	public static void main(String[] args) {
		Voiture v1=new Voiture("Peugeot","208",2021);
		Voiture v2=new Voiture("Volkswagen","Golf",2019);
		v1.afficherDetails();
		v2.setAnnee(2020);
		System.out.println(v2.getModele());
		v2.afficherDetails();
	}
}
