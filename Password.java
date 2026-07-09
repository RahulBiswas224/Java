import java.util.Scanner;

class PasswordOperations 
{
    private int crackedPassword;
    private int length; 
    private int realPassword = 999999;

    void takeLengthOfPassword(Scanner sc)
    {
        System.out.print("Enter length of password : ");
        length = sc.nextInt();
        choseCorrectMethod();
    }

    private void choseCorrectMethod()
    {
        switch (length) 
        {
            case 4:
            {
                crackedPasswordForLengthFour();
                break;
            }
            case 6:
            {
                crackedPasswordForLengthSix();
                break;
            }               
            default:
            {
              System.out.println("Tu po* maraga ");
            }
        }
    }

    private void crackedPasswordForLengthFour()
    {
        long startTime = System.currentTimeMillis();
        for(int i=0;i<10;i++)
        {
            for(int j=0;j<10;j++)
            {
                for(int k=0;k<10;k++)
                {
                    for(int l=0;l<10;l++)
                    {   
                        if(isPasswordCorrect(createNumber(i,j,k,l)))
                        {
                           
                           crackedPassword = createNumber(i,j,k,l);
                        //    return;
                        }
                        System.out.println(i+" "+j+" "+k+" "+l);
                   }   
                }   
            }
        }
        long endTime = System.currentTimeMillis();
        System.out.println((endTime - startTime)/1000+" . "+(endTime - startTime)%1000+" seconds");
    }

    private void crackedPasswordForLengthSix()
    {
        long startTime = System.currentTimeMillis();
        for(int i=0;i<10;i++)
        {
            for(int j=0;j<10;j++)
            {
                for(int k=0;k<10;k++)
                {
                    for(int l=0;l<10;l++)
                    {                         
                        for(int m=0;m<10;m++)
                        {                           
                            for(int n=0;n<10;n++)
                            {
                                if(isPasswordCorrect(createNumber(i,j,k,l,m,n)))
                                {
                                   crackedPassword = createNumber(i,j,k,l,m,n);
                                //    return;
                                }                              
                                System.out.println(i+" "+j+" "+k+" "+l+" "+m+" "+n);
                            }
                        }
                   }   
                }   
            }
        }
        long endTime = System.currentTimeMillis();
        System.out.println((endTime - startTime)/1000+" . "+(endTime - startTime)%1000+" seconds");
    }

    private int createNumber(int ...nums)
    {
        int createdNum = 0;
        int multiplier = 10;
        for(int i=nums.length-2;i>=0;i--)
        {
            createdNum += nums[i]*multiplier;
            multiplier *= 10;
        }
        createdNum += nums[nums.length-1];
        return createdNum;
    }

    private boolean isPasswordCorrect(int createNumber)
    {
        boolean result = false;
        if(createNumber == realPassword)
        {
            result = true;
        }  
        return result;
    }

    void showCrackedPassword()
    {
        System.out.println("The cracked password is : "+crackedPassword);
    }

}


public class Password 
{
    public static void main(String[] args) 
    {
        Scanner sc = new Scanner(System.in);
        PasswordOperations po = new PasswordOperations();
        po.takeLengthOfPassword(sc);
        po.showCrackedPassword();
        
    }

}
