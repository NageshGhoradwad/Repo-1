public class Sum{
	public static void main(String[] args)
	{
		int num=2345,sum=0;
		while(num!=0)
		{
			sum=sum+num%10;
			num=num/10;
		}
	}
}