package histoire;

import personnages.Humain;
import personnages.Commercant;
import personnages.Ronin;
import personnages.Yakuza;

public class HistoireTP4 {
	public static void main(String[] args) {
		Humain humain1 = new Humain("William", "Whisky", 70);

		humain1.direBonjour();
		humain1.acheter("Whisky", 30);
		humain1.boire();
		humain1.acheter("Whisky", 30);
		humain1.acheter("Whisky", 30);

		Commercant commercant = new Commercant("Fr�d�ric", 20);
		commercant.direBonjour();
		commercant.seFaireExtorquer();
		commercant.recevoir(15);
		commercant.boire();

		Yakuza yakuza = new Yakuza("Yaku Le Noir", "Whisky", 100, "Sakura");

		yakuza.direBonjour();
		yakuza.extorquer(commercant);
		
		Ronin ronin = new Ronin("Roro", "shochu", 60);
		ronin.direBonjour();
		ronin.donner(commercant);
		
		ronin.provoquer(yakuza);

	}

}
