
public class Test_Uti {
	public static void main(String[] args) {
		Utilisateur u1=new Utilisateur("abdo");
		Utilisateur u2=new Utilisateur("saad");
		Utilisateur u3=new Utilisateur("ahmed");
		System.out.println("Nombre total d'utiisateurs crees :" + Utilisateur.getCompteurUtilisateur());
	}
}
