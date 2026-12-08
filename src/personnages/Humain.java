package personnages;

public class Humain {
	private static final int TAILLE_MEMOIRE = 30;
	private String nom;
	private String boisson;
	private int argent;
	protected Humain[] memoire = new Humain[TAILLE_MEMOIRE];
	protected int nbConnaissance = 0;
	
	public Humain(String nom, String boisson, int argent) {
		this.nom = nom;
		this.boisson = boisson;
		this.argent = argent;
	}
	
	
	public int getArgent() {
		return argent;
	}
	
	public String getNom() {
		return nom;
	}
	
	
	protected void parler(String texte) {
		System.out.println("(" + nom + ") - " + texte);
	}
	
	public void direBonjour() {
		parler("Bonjour ! Je m'appelle " + nom + " et j'aime boire du " + boisson);
	}
	
	public void boire() {
		parler("Mmmm, un bon verre de " + boisson + " ! GLOUPS !");
	}
	
	public void acheter(String bien, int prix) {
		if (prix <= argent) {
			parler("J'ai " + argent + " sous en poche. Je vais pouvoir m'acheter " + bien + " à " + prix + " sous.");	
			argent-=prix;
		} else {
			parler("Je n'ai plus que " + argent + " sous en  poche. Je ne peux même pas m'offrir " + bien + " à " + prix + " sous.");
		}
	}
	
	protected int gagnerArgent(int gain) {
		return argent+=gain;
	}
	
	protected int perdreArgent(int perte) {
		return argent-=perte;
	}
	
	private void repondre(Humain homme1) {
		direBonjour();
		memoriser(homme1);
	}
	
	protected void memoriser(Humain humain) {
		if (nbConnaissance < TAILLE_MEMOIRE) {
			memoire[nbConnaissance] = humain;
			nbConnaissance++;
		} else {
			for (int i = 0; i < TAILLE_MEMOIRE - 1; i++) {
				memoire[i] = memoire[i + 1];
			}
			memoire[TAILLE_MEMOIRE - 1] = humain;
		}
	}
	
	public void faireConnaissanceAvec(Humain autreHumain) {
		direBonjour();
		autreHumain.repondre(this);
		memoriser(autreHumain);
	}
	
	public void listerConnaissance() {
		StringBuilder liste = new StringBuilder("Je connais beaucoup de monde dont : ");
		for (int i = 0; i < nbConnaissance; i++) {
			liste.append(memoire[i].getNom());
			if (i < nbConnaissance - 1) {
				liste.append(", ");
			}
		}
		parler(liste.toString());
	}

}
