import java.util.Scanner;

public class TemperatureErr 
{
    public static void main(String[] args) 
    {
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter the tempreture : ");
        double celcius = sc.nextDouble();

        try
        {
            if (celcius>35)
            {
                throw new TooHotException("The Temperature is too hot ");
            }
            else if(celcius<5)
            {
                throw new TooColdException("The tempereture is too cold");
            }
            else
            {
                double fer = (celcius*9/5)+32;
                System.out.println("The temperature in ferhenite is : "+fer);
            }
        }
        catch(TooColdException | TooHotException e)
        {
            System.out.println(e.getMessage());
        }
    }

}

class TooColdException extends Exception
{
    public TooColdException(String msg)
    {
        super(msg);
    }
}

class TooHotException extends Exception
{
    public TooHotException(String msg)
    {
        super(msg);
    }
}
