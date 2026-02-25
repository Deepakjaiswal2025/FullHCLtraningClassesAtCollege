package testNGForJava;

public class SimpleInterest {
	
	public double calculateSI(double principle, double rate, double time) {
		if(principle<=0 || rate <=0 || time <=0) {
			throw new IllegalArgumentException("Priciple, Rate and Time must be greter than zero");
				
			
		}
		return (principle *rate * time)/100;
		
		
	}

}
