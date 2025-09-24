//Sthefanny Silva
//Assignment 1
//09.01.23
package assignment_1_silva_sthefanny;
import java.util.Scanner;

public class feeGenerator {

	public static void main(String[] args) {
		//reads input from user
		Scanner scanner = new Scanner(System.in);
		
		//prompt
		System.out.print("Enter Student ID: ");
		String student_Id = scanner.nextLine();
		
		System.out.print("Enter Full Name: ");
		String student_Name = scanner.nextLine();
		
		//parsing is used to convert input strings into integer values
		System.out.print("Enter credit hours for the first class (like 5665/3): ");
		String crn1_Input = scanner.nextLine();
		String[] crn1_Input_Arr = crn1_Input.split("/");
		int crn1 = Integer.parseInt(crn1_Input_Arr[0]);
		int credit_Hour_Number = Integer.parseInt(crn1_Input_Arr[1]);
		
		System.out.print("Enter credit hours for the second class (like 5665/3): ");
		String crn2_Input = scanner.nextLine();
		String[] crn2_Input_Arr = crn2_Input.split("/");
		int crn2 = Integer.parseInt(crn2_Input_Arr[0]);
		int credit_Hour_Number2 = Integer.parseInt(crn2_Input_Arr[1]);
		
		//release system resources
		scanner.close();
		
		//constants
		double credit_Hour_Cost = 120.25;
		double health_And_Id_Fees = 35.00;
		
		//total
		double total = (credit_Hour_Number + credit_Hour_Number2) * credit_Hour_Cost + health_And_Id_Fees;
		
		//output
		System.out.println("\nThank you!");
		System.out.println("Fee invoice prepared for: " + student_Name);
		System.out.println("SIMPLE COLLEGE");
		System.out.println("ORLANDO, FL, 10101");
		System.out.println("**************************");
		System.out.println("Fee Invoice Prepared for: ");
		System.out.println("[" + student_Name + "][" + student_Id + "]");
		System.out.println("1 Credit Hour = $" + credit_Hour_Cost);
		System.out.println("CRN CREDIT HOURS");
		System.out.println(crn1 + " " + credit_Hour_Number + " $ " + (credit_Hour_Number * credit_Hour_Cost));
		System.out.println(crn2 + " " + credit_Hour_Number2 + " $ " + (credit_Hour_Number2 * credit_Hour_Cost));
		System.out.println("Health and ID Fees $" + health_And_Id_Fees);
		System.out.println("----------------------------------------------");
		System.out.println("Total Payments $" + total);

	}

}
