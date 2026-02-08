//Create a class called Calculator
public class Calculator{
	
	//Create a method called add
	public static int add (int a, int b){
		return a + b;
	}
	
	//Create a method called multiply
	public static int multiply (int a,int b){
		return a * b;
	}
	
	//Create a method called square
	public static int square (int a){
		return a * a;
	}
	
	public static void main (String[]args){
		
		//1)Calculate (3*4 + 5*7)^2
		int result1 = square(add(multiply(3,4),multiply(5,7)));
		System.out.print("The result of (3*4 + 5*7)^2 is: " + result1);
		System.out.println();
		
		//2) Calculate (4+7)^2 + (8+3)^2
		int result2 = add(square(add(4,7)),square(add(8,3)));
		System.out.print("The result of (4+7)^2 + (8+3)^2 is: " + result2);
		System.out.println();
	}
}