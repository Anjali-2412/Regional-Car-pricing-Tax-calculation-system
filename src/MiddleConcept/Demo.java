package MiddleConcept;

public class Demo {
	private Demo() {}
	private static volatile Demo instance;
	 public static Demo getInstance() {
		 synchronized (Demo.class) {
			 if(instance==null) {
				 instance = new Demo();
			 }
			return instance;
		}
		
	 }
	
	public static void main(String[] args) {
		Demo d = getInstance();
		Demo d1 = getInstance();
		System.out.println(d.equals(d1));
	}

}
