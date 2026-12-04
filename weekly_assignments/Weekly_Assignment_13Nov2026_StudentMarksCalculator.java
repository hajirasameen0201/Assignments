package weekly_assignments;

import java.util.InputMismatchException;
import java.util.Scanner;

public class Weekly_Assignment_13Nov2026_StudentMarksCalculator {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		Scanner sc = new Scanner(System.in);
		/*System.out.println("Enter size of Array");
		int size=sc.nextInt();*/
		int arr[]=new int[5];
		int totalMarks=0;
		double avgMarks=0;
		System.out.println("Enter marks of 5 subjects: ");
		try {
		for(int i=0;i<6;i++) 
		{
			
			arr[i]=sc.nextInt();
			totalMarks=totalMarks+arr[i];
		}
		avgMarks=totalMarks/5;
		System.out.println("Total Marks :"+totalMarks);
		System.out.println("Average Marks :"+avgMarks);
		}catch (InputMismatchException e)
		{
			System.out.println("Invalid input! Please enter integer marks.");
		}
		catch(ArrayIndexOutOfBoundsException e)
		{
			System.out.println("Array Index Out Of Bounds Exception");
		}
		finally
		{
			System.out.println("Marks calculation process completed");

		}
		sc.close();
	}

}
