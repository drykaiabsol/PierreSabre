package histoire;

import personnages.Commercant;
import personnages.Humain;
import personnages.Yakuza;

public class HistoireTP4 {
	public static void main(String[] args) {
		Humain humain1 = new Humain("William", "Whisky", 70);

		humain1.direBonjour();
		humain1.acheter("Whisky", 30);
		humain1.boire();
		humain1.acheter("Whisky", 30);
		humain1.acheter("Whisky", 30);

		Commercant commercant = new Commercant("Frédéric", 20);
		commercant.direBonjour();
		commercant.seFaireExtorquer();
		commercant.recevoir(15);
		commercant.boire();

		Yakuza yakuza = new Yakuza("Yaku Le Noir", "Whisky", 100, "Sakura");

		yakuza.direBonjour();
		yakuza.extorquer(commercant);

	}

}
