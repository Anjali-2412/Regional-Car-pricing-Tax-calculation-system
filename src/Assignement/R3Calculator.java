package Assignement;

public class R3Calculator implements PriceCalculator {

	@Override
	public double calculatePrice() {
		
		return 20000;
	}

	@Override
	public double calculateTax() {
		
		return calculatePrice()*0.14;
	}
	
}
