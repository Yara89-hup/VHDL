package FabrikMethod;

import java.io.BufferedReader;
import java.io.FileReader;

public class ConcreteProductB extends Product {
	private BufferedReader bReader;

	public ConcreteProductB() throws Exception {
		super();
		this.bReader = new BufferedReader(new FileReader("Moebelstueck.txt"));
	}

	@Override
	public String[] leseAusDatei() throws Exception {

		String[] ergebinzeile = new String[5];
		String zeile = bReader.readLine();
		int i = 0;
		while (i < ergebinzeile.length) {
			ergebinzeile[i] = zeile;
			zeile = bReader.readLine();
			i++;

		}
		return ergebinzeile;
	}

	@Override
	public void schliesseDatei() throws Exception {
		// if (bReader != null) {
		bReader.close();
	}

}
