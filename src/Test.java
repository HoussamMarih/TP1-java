
public class Test {

	public static void main(String[] args) {
		Article pc= new Article("HP",2000);
		Article phone=new Article("iphone",3000);
		Article casque= new Article("apple",500);
		Panier panier=new Panier();
		panier.AjouterArticle(pc);
		panier.AjouterArticle(phone);
		panier.AjouterArticle(casque);
		panier.afficherPanier();
	}

}
