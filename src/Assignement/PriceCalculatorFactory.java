package Assignement;

import java.util.HashMap;
import java.util.Map;

public class PriceCalculatorFactory {
	private static final Map<Region,PriceCalculator> calculatorMap= new HashMap<>();
	
	static {
		calculatorMap.put(Region.R1, new R1Calculator());
		calculatorMap.put(Region.R2, new R2Calculator());
		calculatorMap.put(Region.R3, new R3Calculator());
		calculatorMap.put(Region.R4, new R4Calculator());
	}
	
	public static PriceCalculator geCalculator(Region region) {
		return calculatorMap.get(region);
		
	}
}
