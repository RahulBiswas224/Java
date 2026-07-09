import java.util.Scanner;

class Operetions
{
    private int size;
    private int isbnNumArr[]; 
    private char isbnCharArr[];

    void setData(String num)
    {     
        size = num.length();
        isbnNumArr = new int[size];
        isbnCharArr = num.toCharArray();
        for(int i=0;i<size;i++)
        {
            isbnNumArr[i] = isbnCharArr[i] - '0';
        }
    }

    boolean checkIsbn()
    {
        int sum = 0,idx = 1;
        for(int i=size-1;i>=0;i--)
        {
            sum += isbnNumArr[i] * idx;
            idx++;
        }
        System.out.println(sum);

        if(sum%11 == 0)
        {
            return true;
        }
        else
        {
            return false;
        }

    }

    void showIsbn()
    {
        if(checkIsbn())
        {
            System.out.println("The num is ISBN ");
        }
        else
        {
            System.out.println("The num is not ISBN ");  
        }
    }

}

class IsbnNumber 
{
   public static void main(String args[])
   {
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter num : ");
        String num = sc.nextLine();
        if(num.length() == 10 || num.length() == 13)
        {
            Operetions op = new Operetions();
            op.setData(num);
            op.showIsbn();        
        }
        else
        {
            System.out.println("Enter 10 or 13 digit num only ......");
        }      
        sc.close();
   }
}
