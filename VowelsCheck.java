package switchCaseExamples;

public class VowelsCheck {

	public static void main(String[] args) {

		char vowels = 'b';
		
		switch(vowels)
		{
		case 'a':
			System.out.println(vowels +": is a Vowels...");
			break;
			
		case 'e':
			System.out.println(vowels +": is a Vowels...");
			break;
			
		case 'i':
			System.out.println(vowels +": is a Vowels...");
			break;
			
		case 'o':
			System.out.println(vowels +": is a Vowels...");
			break;
			
		case 'u':
			System.out.println(vowels +": is a Vowels...");
			break;
			
		default :
			System.out.println(vowels +": This is not Vowels...");
		}
	}

}
