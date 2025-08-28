package core;

public class Array_3 {

	public static void main(String[] args) {
		int[] arr=new int[5];
		arr[0]=7;
		arr[1]=8;
		arr[2]=10;
		arr[3]=11;
		arr[4]=14;
		for(int i=0;i<5;i++)
		{
			boolean flag=false;
			int num=arr[i];
			for(int j=2;j<num;j++)
			{
				if(num %j==0)
				{
					flag=true;
				}
			}
			if(flag==true)
			{
				System.out.println("composite"+arr[i]);
			}
			else
			{
				System.out.println("prime"+arr[i]);
			}
		}
	}

}
