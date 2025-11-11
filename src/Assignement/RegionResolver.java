package Assignement;

import java.util.HashMap;
import java.util.Map;

public class RegionResolver {
	private static final Map<String, Region> countryMap = new HashMap<>();
	
	static {
		countryMap.put("usa", Region.R1); // USA
		countryMap.put("germany", Region.R2); //Europe
		countryMap.put("france", Region.R2); //Europe
		
	
		countryMap.put("india", Region.R3); //Asia
		countryMap.put("japan", Region.R3);
		countryMap.put("china", Region.R3);
		
		countryMap.put("egypt", Region.R4); //Africa
		countryMap.put("kenya", Region.R4);
	}
	
	public static Region getRegionByCountry(String country) {
		if(country == null){
			return null;
		}
		return countryMap.get(country.toLowerCase());
	}
	
	
}
