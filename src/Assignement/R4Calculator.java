package Assignement;

public class R4Calculator implements PriceCalculator{

	@Override
	public double calculatePrice() {
		
		return 15000;
	}

	@Override
	public double calculateTax() {
		
		return calculatePrice()*0.12;
	}

}
