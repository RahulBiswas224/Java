import java.util.Scanner;

class NoMatchfoundExceptionTest 
{
    public static void main(String[] args) 
    {
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter university name : ");
        String unName = sc.nextLine();
        String realName = "Brainware";

        try
        {
            if(unName.equalsIgnoreCase(realName))
            {
                System.out.println("Thank you for chosing us .......");
            }
            else
            {
                throw new NoMatchfoundException("Sorry for not chossing us ......");
            }
        }
        catch(NoMatchfoundException e)
        {
            System.out.println(e.getMessage());
        }
        sc.close();
    }
}

class NoMatchfoundException extends Exception
{
    public NoMatchfoundException(String msg)
    {
        super(msg);
    }
}
