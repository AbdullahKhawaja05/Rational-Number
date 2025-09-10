package RationalNumber;

public class RationalNumber {
	
	private  int numerator;     //encapsulation
	private int denominator;  // instance variables
	
	public RationalNumber(int numerator, int denominator) {   // parameterized constructor
		
		this.numerator = numerator;       // this.numerator = objects instance variable .... numerator = local parameter of constructor
		setDenominator(denominator);      // calls setDenominator to make sure denominator is not 0 
	}
	
	public void setNumerator(int numerator) {      
		this.numerator = numerator;            // once again here this.numerator = object instance variable declared at start of program
	                                           // numerator = local parameter in this specific constructor
	}
	
	public void setDenominator(int denominator) {    
		
		if(denominator == 0) {                     // checking if denominator is 0       
			
			this.denominator = 1;
		}
		
		else {
			
			this.denominator = denominator;
		}
		
		
	}
	
	public int getNumerator() {                  
		return numerator;            // this is also instance variable
	}
	
	public int getDenominator() {
		return denominator;               // instance variable, they will run till object isnt destroyed
	}
	
	public RationalNumber add(RationalNumber other) {            // this is addition method, other here is referred to a second object
		
		int newNum = (this.numerator * other.denominator) + (this.denominator * other.denominator);
		int newDen = (this.denominator * other.denominator);
		return  new RationalNumber(newNum, newDen);
	}
	
	public RationalNumber subtract(RationalNumber other) {           // other here is second object, the second object will also have numerator and denominator instance variables 
		
		int newNum = (this.numerator * other.denominator) - (this.denominator * other.denominator);
		int newDen = (this.denominator * other.denominator);
		return  new RationalNumber(newNum, newDen);
	}
	
	public static int lcm (int a, int b) {            // lcm
		return (a * b) / gcd(a, b);
		
	}
	 
	public static int gcd(int a, int b) {               //gcd to use in lcm
		return (b == 0) ? a : gcd(b, a % b);
	}
	
	@Override 
	
	public String toString() {                  // used to print output in fraction form
		
		return numerator + "/" + denominator;
	}

	}
	


