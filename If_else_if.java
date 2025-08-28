package practics;
//import java.util.Scanner;
public class If_else_if {

	public static void main(String[] args) {
		//Scanner sc=new Scanner(System.in);
		//System.out.println("Enter the age:");
		//int age = sc.nextInt();
		int age=18;
		if(age<=12)
		{
			System.out.println("child");
		}
		else if(age>12 && age<=18)
		{
			System.out.println("Teenager");
		}
		else if(age>18)
		{
			System.out.println("Adult");
		}
		else
		{
			System.out.println("incorrect age");	
		}

	}

}
