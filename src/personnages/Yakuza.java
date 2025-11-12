package personnages;

public class Yakuza extends Humain {
	private int reputation = 0;
	private String clan;

	public Yakuza(String nom, String boissonFavorite, int argent, String clan) {
		super(nom, boissonFavorite, argent);
		this.clan = clan;
	}
	
	public int getReputation() {
		return this.reputation;
	}

	public void extorquer(Commercant victime) {
		parler("Tiens, tiens, ne serait-ce pas un faible marchand qui passe par l� ?");
		parler(victime.getNom() + ", si tu tiens � la vie donne moi ta bourse!");
		int argentVole = victime.seFaireExtorquer();
		
		gagnerArgent(argentVole);
		
		this.reputation++;
		parler("J�ai piqu� les " + argentVole + " sous de " + victime.getNom() + ", ce qui me fait " + getArgent()
				+ " sous dans ma\r\n" + "poche. Hi ! Hi !");
	}
	
	public int perdre() {
		int argentPerdu = this.argent;
		perdreArgent(argentPerdu);
		this.reputation--;
		parler("J'ai perdu mon duel et mes " + argentPerdu + " sous, snif... J'ai déshonoré le clan de " + this.clan + ".");
		return argentPerdu;
	}
	
	public void gagner(int gain) {
		gagnerArgent(gain);
		this.reputation++;
		parler("Ce ronin pensait vraiment battre " + getArgent() + " du clan de " + this.clan + "? Je l'ai dépouillé de ses " + gain + " sous.");
	}

}
