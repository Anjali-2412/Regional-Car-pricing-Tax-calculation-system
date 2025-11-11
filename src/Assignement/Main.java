package Assignement;

public class Main {
	public static void main(String[] args) {
		String country = "France";
		Region region  = RegionResolver.getRegionByCountry(country);
		
		if(region==null) {
			System.out.println("country not supported!");
			return ;
		}
		
		Car car = new Car(country, region);
		
		PriceCalculator calculator = PriceCalculatorFactory.geCalculator(car.getRegion());
		
		if(calculator==null) {
			System.out.println("no calculator found!");
			return ;
		}
		double price = calculator.calculatePrice();
		double tax = calculator.calculateTax();
		double total = price+tax;
		
		System.out.println("country : "+car.getCountry());
		System.out.println("Region : "+car.getRegion());
		System.out.println("price : "+price);
		System.out.println("tax : "+tax);
		System.out.println("Total : "+total);
		
		
	}
}
