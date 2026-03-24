class Prime
{
	public static void main(String args[])
	{
	for(int num=1;num<=100;num++)
	{
		if(num<2)
		{
		continue;
		}
		Boolean isprime= true;
		for(int i=2;i<num/2;i++)
		{
			if(num%i==0)
			{
				isprime= false;
				break;
			}
		}
		if(isprime)
		{
			System.out.println(num+ "");
		}
	}

}

}