public class Prime
{
	public static void main(String[] args)
	{
		Boolean flag=true; 
		int num=11;
		for(int i=2; i< num/2; i++)
		{
			if(num%i==0)
			{
				flag=false;
				break;
			}
		}
		if(flag)
		{
			System.out.println("The number is prime");
		}
		else
		{
			System.out.println("The number is not prime");
		}
	}
}