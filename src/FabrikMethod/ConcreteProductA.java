package FabrikMethod;

import java.io.BufferedReader;
import java.io.FileReader;

public class ConcreteProductA extends Product {
	private BufferedReader br;

	public ConcreteProductA() throws Exception {
		super();
		this.br = new BufferedReader(new FileReader("Moebelstueck.csv"));
	}

	public String[] leseAusDatei() throws Exception {
		String[] zeile = br.readLine().split(";");
		return zeile;
	}

	@Override
	public void schliesseDatei() throws Exception {
		br.close();

	}

}
