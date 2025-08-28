package practics;
//import java.util.Scanner;
public class While {

	public static void main(String[] args) {
		//Scanner sc=new Scanner(System.in);
		//System.out.println("enter the number:");
		//int n= sc.nextInt();
		int num=1;
		int sum=0;
		while(num<5)
		{
			
			System.out.println(num);
			sum = sum + num;
			num++;
		}
		System.out.println("sum"+sum);
	}

}
