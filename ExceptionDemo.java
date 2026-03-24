class ExceptionDemo
{
    public static void main(String[] args)
    {
        int a=10;
        int b=0;
        
        try
        {
            int c=a/b;
            System.out.println(c);
        }
        catch(ArithmeticException c)
        {
            System.out.println("cannot divide by zero");
        }
    }
}