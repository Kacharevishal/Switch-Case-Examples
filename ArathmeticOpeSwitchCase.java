package switchCaseExamples;

public class ArathmeticOpeSwitchCase {

	public static void main(String[] args) {

		char operator = '*';
		int num1 = 20;
		int num2 = 10;
		
		switch(operator)
		{
		case '+':
			System.out.println("Addition of: "+num1 +" + "+ num2 + " = "+(num1 + num2));
			break;
			
		case '-':
			System.out.println("Substraction of: "+num1 +" - "+ num2 + " = "+(num1 - num2));
			break;
			
		case '*':
			System.out.println("Multiplication of: "+num1 +" * "+ num2 + " = "+(num1 * num2));
			break;

		case '/':
			System.out.println("Division of: "+num1 +" / "+ num2 + " = "+(num1 / num2));
			break;
			
		default :
			System.out.println("Invalid Input Please Entere Valid Input");

		}
		
	}

}
