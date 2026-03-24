class ThrowDemo
{
	public static void main(String[] args)
	{
		int age=15;
		if(age<18)
		{
			throw new ArithematicException("Not eligible to vote");
		}
		System.out.println("Eligible to vote");
	}
}
