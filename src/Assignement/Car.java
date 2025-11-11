package Assignement;
enum Region{
	R1,R2,R3,R4;
}
public class Car {
		private String country;
		private Region region;
		
		public Car(String country,Region region) {
			this.country=country;
			this.region=region;
		}
		public String getCountry() {
			return country;
		}
		public Region getRegion() {
			return region;
		}
}
