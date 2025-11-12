package FabrikMethod;

public class ConreteCreatorAB extends Creator {

	public Product fathorProduct(String typ) throws Exception {

		if (typ.equals("csv")) {
			return new ConcreteProductA();
		} else {
			return new ConcreteProductB();
		}
	}

}
