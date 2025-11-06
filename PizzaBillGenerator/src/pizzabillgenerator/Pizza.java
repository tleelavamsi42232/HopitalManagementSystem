
package pizzabillgenerator;


public class Pizza {
	private int price;
	private boolean veg;
	
	public Pizza(boolean veg) {
		this.veg=veg;
		if(this.veg) {
			this.price = 300;
		}
		else {
			this.price = 400;
		}
	}
	
	
	public void addExtraCheese(){
		System.out.println("Extra Cheese added.");
		this.price += 100;
	}
	
	public void addExtraToppings(){
		System.out.println("Extra Toppings added.");
		this.price += 100;
	}
	
	public void takeAway() {
		System.out.println("Take Away included.");
		this.price += 20;
	}
	
	public void getBill() {
		System.out.println("The total bill is:"+this.price);
		
	}
	
	
}
