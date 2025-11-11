package Assignement;

public class R1Calculator implements PriceCalculator {

	@Override
	public double calculatePrice() {
		
		return 50000;
	}

	@Override
	public double calculateTax() {
		
		return calculatePrice()*0.10;
			
	}

}
