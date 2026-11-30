package personnages;

public class Humain {
	private String nom;
	private String boisson;
	private int argent;
	
	public Humain(String nom, String boisson, int argent) {
		this.nom = nom;
		this.boisson = boisson;
		this.argent = argent;
	}
	
	public String getNom() {
		return nom;
	}
	
	public int getArgent() {
		return argent;
	}
	
	public void parler(String texte) {
		System.out.println("(" + getNom() + ") - " + texte);
	}
	
	public void direBonjour() {
		parler("Bonjour ! Je m'appelle " + getNom() + 
				" et j'aime boire du " + boisson + ".");
	}
	
	public void boire() {
		parler("Mmmm, un bon verre de " + boisson + " ! GLOUPS !");
	}
	
	public void acheter(String bien, int prix) {
		parler("J'ai " + getArgent() + "en poche. "
				+ "Je vais pouvoir m'offrir un boisson à" + prix + " sous.");
	}
	
	public void gagnerArgent(int prix) {
		argent+=prix;
	}
	
	public void perdreArgent(int prix) {
		argent-=prix;
		
	}
			

}

public class Commercant extends Humain{
	public int seFaireExtorquer(int argentPerdu) {
		
		return argentPerdu;
	}
}

