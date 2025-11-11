package Assignement;

public class R2Calculator implements PriceCalculator {

	@Override
	public double calculatePrice() {
		
		return 35000;
	}

	@Override
	public double calculateTax() {
		
		return calculatePrice()*0.15;
	}

}
