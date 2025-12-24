
public class Panier {
private Article[] articles;
private int nombreArticles;

public Panier() {
	this.articles=new Article[5];
	this.nombreArticles=0;
}
public void AjouterArticle(Article article) {
	if(this.nombreArticles<5) {
	this.articles[nombreArticles++]=article;
	}else {
		System.out.println("panier pleine");
	}
}
public double calculerTotal() {
	double somme=0;
	for(Article i:articles) {
		somme+=i.getPrix();
	}
	return somme;
}
public void afficherPanier() {
	for(int i=0;i<this.nombreArticles;i++) {
		System.out.println(articles[i].toString());
	}
}
}