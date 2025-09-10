package RationalNumber;

public class Main {
	
	public static void main(String[] args) {
        RationalNumber r1 = new RationalNumber(1, 2);                   
        RationalNumber r2 = new RationalNumber(2, 3); 
        int lcmValue = RationalNumber.lcm(r1.getDenominator(), r2.getDenominator());

        

        RationalNumber sum = r1.add(r2);
        RationalNumber diff = r1.subtract(r2);

        System.out.println("Sum: " + sum);       
        System.out.println("Difference: " + diff); 
        System.out.println("LCM of denominators = " + lcmValue);
    }


}
