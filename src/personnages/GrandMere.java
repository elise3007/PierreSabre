package personnages;
import java.util.Random;

public class GrandMere extends Humain {
	
	private static final int TAILLE_MEMOIRE_GM = 5;
	private Random random = new Random();
	
	private enum TypeHumain {
		COMMERCANT("un commerçant"), RONIN("un ronin"), SAMOURAI("un samouraï"), YAKUZA("un yakuza"), GRAND_MERE("une grand-mère"), HABITANT("un habitant");
		
		private String nom;
	
		TypeHumain(String nom) {
			this.nom = nom;
		}
	
		@Override
		public String toString() {
			return nom;
		}
	}

	public GrandMere(String nom, int argent) {
		super(nom, "tisane", argent);
		this.memoire = new Humain[TAILLE_MEMOIRE_GM];
	}
	
	@Override
	protected void memoriser(Humain humain) {
		if (nbConnaissance < TAILLE_MEMOIRE_GM) {
			memoire[nbConnaissance] = humain;
			nbConnaissance++;
		} else {
			parler("Oh ma tête ! Je ne peux plus retenir le nom d'une personne supplémentaire !");
		}
	}
	
	private String humainHasard() {
		TypeHumain[] types = TypeHumain.values();
		return types[random.nextInt(types.length)].toString();
	}

	public void ragoter() {
		for (int i = 0; i < nbConnaissance; i++) {
			Humain personne = memoire[i];
			if (personne instanceof Traitre) {
				parler("Je sais que " + personne.getNom() + " est un traître. Petit chenapan !");
			} else {
				parler("Je crois que " + personne.getNom() + " est " + humainHasard());
			}
		}
	}

}
