package switchCaseExamples;

public class EvenOdd {

	public static void main(String[] args) {
		
		int num = 5;
		
		switch(num % 2)
		{
		case 0:
			System.out.println(num+": is a Even Number");
			break;
			
		case 1:
			System.out.println(num+": is a Odd Number");
			break;
		}
	}

}
