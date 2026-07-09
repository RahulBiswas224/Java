import java.util.Scanner;

class FactTrailngZeroOperations
{
    private int num;
    private long factVal;
    private int factTrailZeroCount;

    void setData(int userNum)
    {
        num = userNum;
    }
    
    long factorial(int num)
    {
        if(num == 0 || num == 1)
        {
            return 1;
        }
        else
        {
            return num * factorial(num - 1);
        }
    }
    
    int factTrailZeroCount()
    {
        String strFact = factVal+"";
        int count = 0;
        
        for(int i=strFact.length()-1;i>=0;i--)
        {
            if(strFact.charAt(i) != '0')
            {
                break;
            }
            else
            {
                count++;
            }
        }
        return count;
    }
    
    void factorial()
    {
        factVal = factorial(num);
        factTrailZeroCount = factTrailZeroCount();
    }

    void showFact()
    {
        System.out.println("\nThe factorial is : "+factVal);
        System.out.println("The trailing zero count is : "+factTrailZeroCount);
    }
    
}

class FactTrailngZero
{
    public static void main(String args[])
   {
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter number  : ");   
        int num = sc.nextInt();
        FactTrailngZeroOperations ftz = new FactTrailngZeroOperations();
        ftz.setData(num);
        ftz.factorial();
        ftz.showFact();         
        sc.close();     
   }
}

