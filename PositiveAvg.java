import java.util.Scanner;

class PositiveAvgOperations
{
    private int numArr[];

    void setData(int size)
    {
        numArr = new int[size];
    }

    void takeData(Scanner sc)
    {
        // Scanner sc = new Scanner(System.in);
        for(int i=0;i<numArr.length;i++)
        {
            System.out.print("Enter value : ");
            numArr[i] = sc.nextInt();
        }
    }

    void showData()
    {
        for(int i=0;i<numArr.length;i++)
        {
            System.out.print(numArr[i]+"\t");
        }
    }

    double posAverage()
    {
        double sum = 0;
        int count = 0;
        for(int i=0;i<numArr.length;i++)
        {
            if(numArr[i]>0)
            {
                sum += numArr[i];
                count++;
            }        
        }
        return  sum/count;
    }

    void showAvg()
    {
        System.out.println("\nThe average of all positiv num is : "+posAverage());
    }

    void main(int num)
    {
        System.out.println("i love you "+num+" times");
    }
    

}

class PositiveAvg
{
    public static void main(String args[])
   {
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter size of array : ");   
        int size = sc.nextInt();
        PositiveAvgOperations pao = new PositiveAvgOperations();
        pao.setData(size);
        pao.takeData(sc);
        pao.showData();
        pao.showAvg();
        pao.main(3000);
        sc.close();
  
   }
}

