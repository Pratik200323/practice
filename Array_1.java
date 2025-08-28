package core;

public class Array_1 {

	public static void main(String[] args) {
		int num=41;
		boolean flage= false;
		for(int i=2;i<41;i++)
		{			
			if(num%i==0)
			{
			flage=true;
			}
		}
		if(flage==true)
		{
			System.out.println("composite");
		}
		else
		{
			System.out.println("prime");
		}
		}
}
