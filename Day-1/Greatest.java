public class Greatest
{
public static void main(String[] args)
	{
		int a=3;
		int b=3;
		int c=3;
		int num=(a>b && a>c) ? a :
			(b>c) ? b : c;
		System.out.println(num);
	}
}