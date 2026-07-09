import java.util.Scanner;

class FactorialWithErrOpe
{
    private int num;
    private int test;
    private int facto;

    FactorialWithErrOpe(int num)
    {
        this.num = num;
        this.test = num;
    }

    boolean isNegitive()
    {
        boolean result = false;
        if(num<0)
        {
            result = true;
        }

        return result;
    }

    private int factorial(int test)
    {
        if(test == 1 || test == 0)
        {
            return 1;
        }
        else
        {
            return test*factorial(test-1);
        }
    }

    void showFactorial()
    {
        facto = factorial(num);
        System.out.println("The factorial of "+num+" is : "+facto);
    }
}


public class FactorialWithErr 
{
    public static void main(String[] args) 
    { 
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter the value : ");
        int num = sc.nextInt();

        FactorialWithErrOpe ferr = new FactorialWithErrOpe(num);

        try
        {
            if(ferr.isNegitive())
            {
                throw new IllegalArgumentException("Please enter positive values only ....");
            }
            else
            {
                // ferr.factorial(num);
                ferr.showFactorial();
            }

        }
        catch(IllegalArgumentException e )
        {
            System.out.println(e.getMessage());
        }
        sc.close();
    }
}

class IllegalArgumentException extends Exception
{
    IllegalArgumentException(String msg)
    {
        super(msg);
    }
}