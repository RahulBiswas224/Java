import java.util.Scanner;

class SecondLargestOperations
{
    private int numArr[];

    void setData(int size)
    {
        numArr = new int[size];
    }

    void takeData(Scanner sc)
    {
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
    
    int secondLargestEle()
    {
        int max = numArr[0];
        int secondMax = 0;
        for(int i=1;i<numArr.length;i++)
        {
            if(numArr[i]>max)
            {
                secondMax = max;  
                max = numArr[i]; 
            }    
            else
            {
                if(numArr[i]>secondMax && numArr[i]<max)
                {
                    secondMax = numArr[i];   
                }
            }    
        }
        return secondMax;
    }

    void showSecondLargest()
    {
        System.out.println("\nThe second largest element is : "+secondLargestEle());
    }
    

}

class SecondLargest
{
    public static void main(String args[])
   {
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter size of array : ");   
        int size = sc.nextInt();
        SecondLargestOperations slo = new SecondLargestOperations();
        slo.setData(size);
        slo.takeData(sc);
        slo.showData();
        slo.showSecondLargest();
        sc.close();
        
        // 11 50 23

   }
}


