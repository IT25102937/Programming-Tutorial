public class Calculator {
	
	// add
	public static int add(int num1, int num2) {
		return num1 + num2; 
	}
	
	//	multiply
	public static int multiply(int num1, int num2) {
		return num1 * num2; 
	}
	
	//	square
	public static int square(int num1) {
		return num1 * num1; 
	}
	
	public static void main (String[] args) {
		
		// first expression (3*4+5*7)^2
		System.out.println("(3*4+5*7)^2: " + square(add(multiply(3, 4), multiply(5, 7))));
		
		// second expression (4+7)^2 + (8+3)^2
		System.out.println("(4+7)^2 + (8+3)^2: " + add(square(add(4, 7)), square(add(8, 3))));
	}
}