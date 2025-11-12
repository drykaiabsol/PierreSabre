package personnages;

public class Ronin extends Humain {
	private int honneur = 1;
	
	public Ronin(String nom, String boissonFavorite, int argent) {
		super(nom, boissonFavorite, argent);
	}
	
	public void donner(Commercant beneficiaire) {
			int don = (int) (getArgent() * 0.10);
			perdreArgent(don);
			parler(beneficiaire.getNom() + " prend ces " + don + " sous. ");
			beneficiaire.recevoir(don);
	}
	
	public void provoquer(Yakuza adversaire) {
		parler("Je t'ai retrouvé vermine, tu vas payer pour ce que tu as fait à ce pauvre marchand!");
		
		int force = this.honneur * 2;
		
		if (force >= adversaire.getReputation()) {
			this.honneur++;
			int gain = adversaire.perdre();
			gagnerArgent(gain);
			parler("Je t'ai eu petit Yakuza! ");
		}else {
			this.honneur--;
			int perte = this.argent;
			perdreArgent(perte);
			adversaire.gagner(perte);
			parler("J'ai perdu contre ce Yakuza, mon honneur et ma bourse en ont pris un coup.");
		}
	}

}
