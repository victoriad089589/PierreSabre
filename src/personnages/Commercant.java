package personnages;

public class Commercant extends Humain{
	
	public Commercant(String nom, int argent) {
		super(nom,null,argent);
	}
	
	public int seFaireExtorquer(int argentPerdu) {
		return argentPerdu;
	}
	
	public void recevoir(int argent) {
		parler("tysm");
	}

}