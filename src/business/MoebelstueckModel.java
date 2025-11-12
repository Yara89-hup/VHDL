package business;

import java.io.BufferedWriter;
import java.io.FileWriter;

import FabrikMethod.ConreteCreatorAB;
import FabrikMethod.Creator;
import FabrikMethod.Product;

public class MoebelstueckModel {
	private Moebelstueck moebelstueck;

	public Moebelstueck getMoebelstueck() {
		return moebelstueck;
	}

	public void setMoebelstueck(Moebelstueck moebelstueck) {
		this.moebelstueck = moebelstueck;
	}

	public void leseAusDatei(String typ) throws Exception {

		Creator creator = new ConreteCreatorAB();
		Product readerProduct = creator.fathorProduct(typ);

		// BufferedReader ein = new BufferedReader(new FileReader("Moebelstueck.csv"));

		String[] zeile = readerProduct.leseAusDatei();
		this.moebelstueck = new Moebelstueck(zeile[0], zeile[1], zeile[2], Float.parseFloat(zeile[3]),
				zeile[4].split("_"));
		readerProduct.schliesseDatei();
		;

	}

	public void schreibeMoebelstueckeInCsvDatei() throws Exception {
		BufferedWriter aus = new BufferedWriter(new FileWriter("MoebelstueckeAusgabe.csv", true));
		aus.write(moebelstueck.gibMoebelstueckZurueck(';'));
		aus.close();

	}

}
