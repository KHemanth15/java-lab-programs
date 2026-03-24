import mypack.Operations;
class MainOperations
{
	public static void main(String args[])
	{
		Operations op= new Operations();
		System.out.println("addition      : " +op.add(100,200));
		System.out.println("subatraction  : " +op.sub(100,200));
		System.out.println("multiplication: " +op.mul(100,200));
		System.out.println("division      : " +op.div(1000,100));
	}
}
