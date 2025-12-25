package switchCaseExamples;

public class ElectricityBill {

	public static void main(String[] args) {
		// Domestic, Commercial, Industrial
		
		String area = "Industrial";
		
		switch(area)
		{
		case "Domastic":
			System.out.println("electricity rate in Domastic Area 10Rs per Unit...");
			break;
			
		case "Commercial":
			System.out.println("electricity rate in Commercial Area 20Rs per Unit...");
			break;
			
		case "Industrial":
			System.out.println("electricity rate in Industrial Area 50Rs per Unit...");
			break;
		}

	}

}
