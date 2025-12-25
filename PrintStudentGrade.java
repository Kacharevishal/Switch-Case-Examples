package switchCaseExamples;

public class PrintStudentGrade {

	public static void main(String[] args) {

		char grade = 'C';
		
		switch(grade)
		{
		case 'A':
			System.out.println("Range -> 90 to 100  -> Excellent...!");
			break;
			
		case 'B':
			System.out.println("Range -> 75 to 89  -> Good...!");
			break;
			
		case 'C':
			System.out.println("Range -> 60 to 74  -> Average...!");
			break;
			
		case 'D':
			System.out.println("Range -> 35 to 59  -> Poor");
			break;
			
		case 'F':
			System.out.println("Range -> 90 to 100  -> Sorry...! You are Failed");
			break;
		default:
			System.out.println("Invalid Input Please Enter Valid Input...");
		}
	}

}
