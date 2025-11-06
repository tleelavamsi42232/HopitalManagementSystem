package pizzabillgenerator;

public class DeluxPizza extends Pizza{

	public DeluxPizza(boolean veg) {
		super(veg);
		addExtraCheese();
		addExtraToppings();
	}

}
