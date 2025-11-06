package pizzabillgenerator;

import java.util.Scanner;


public class Main {

	public static void main(String[] args) {
		System.out.println("Enter if you want Veg(true)/NV(false):");
		Scanner sc = new Scanner(System.in);
		boolean pizza = sc.nextBoolean();
		System.out.println("Enter true for Normal Pizza false for DeluzPizza");
		boolean type=sc.nextBoolean();
		if(type) {
			Pizza p = new Pizza(pizza);
			System.out.println("Do you need Extra Cheese if yes:true else:false");
			boolean cheese=sc.nextBoolean();
			if (cheese) {
				p.addExtraCheese();
			}
			System.out.println("Do you need Extra Toppings if yes:true else:false");
			boolean toppings=sc.nextBoolean();
			if (toppings) {
				p.addExtraToppings();
			}
			System.out.println("Take Away? if yes: true, else: false");
			boolean takeaway=sc.nextBoolean();
			if (takeaway) {
				p.takeAway();
			}
			p.getBill();
		}
		else {
			Pizza p=new DeluxPizza(pizza);
			System.out.println("Take Away? if yes: true, else: false");
			boolean takeaway=sc.nextBoolean();
			if (takeaway) {
				p.takeAway();
			}
			p.getBill();
		}
	
	}

}
