import java.util.Scanner;

class FcfsOperations
{
    private int arrSize;
    private String process[];
    private int arrivalTime[];
    private int tempArrivalTime[];
    private int burstTime[];
    private int completionTime[];
    private int turnAroundTime[];
    private int waittingTime[];
    private float avgWatting;

    void setData(int size)
    {
        arrSize = size;
        process = new String[size];
        arrivalTime =new int[size];
        tempArrivalTime = new int[size];
        burstTime = new int[size];
        completionTime = new int[size];
        turnAroundTime =new int[size];
        waittingTime =new int[size];  
        for(int i=0;i<arrSize;i++)
        {   

            process[i]="p"+i;
            completionTime[i] = 0;
            turnAroundTime[i] = 0;
            waittingTime[i] = 0;

        }     
    } 

    void takeArrivalTime(Scanner sc)
    {
        
        for(int i=0;i<arrSize;i++)
        {
            System.out.print("enter arrivaltime : ");
            arrivalTime[i]=sc.nextInt();
            tempArrivalTime[i]=arrivalTime[i];
        }
        
    }

    
    void takeBurstTime(Scanner sc)
    {
        
        for(int i=0;i<arrSize;i++)
        {
            System.out.print("enter bursttime : ");
            burstTime[i]=sc.nextInt();
        }
    }

    int min()
    {
        int min = tempArrivalTime[0];
        for(int i=0;i<arrSize;i++)
        {
            if(tempArrivalTime[i]<min)
            {
                min = tempArrivalTime[i];
            }
        }

        return min;  
    }

    int minAtPos()
    {
        int min = tempArrivalTime[0];
        int pos = 0;
        for(int i=0;i<arrSize;i++)
        {
            if(tempArrivalTime[i]<min)
            {
                min = tempArrivalTime[i];
                pos = i;
            }
        }
        return pos;  
    }

    int check(int k,int temp[])
    {
        int i = k;
        // int m = k;
        int currMinArrival = min();
        int currPos = minAtPos();

        if(i<currMinArrival)
        {
            i++;
        }
        else
        {
            int j = 0;
            while (j<burstTime[currPos])
            {
                temp[i] = burstTime[currPos];
                i++;
                j++;
            }
            tempArrivalTime[currPos] = 99;
        }

        completionTime[currPos] = i;

        // if(i<0 && i>100)
        // {
        //     return m;
        // }
        
        return i;
    }


    void completionValue()
    {
        int sumBurst=0,i=0;
        
        for(int m=0;m<arrSize;m++)
        {
            sumBurst+=burstTime[m];
        }
        
        sumBurst+=min();
        int temp[] = new int[sumBurst];

        while (true) 
        {
            if(i == sumBurst)
            {
                return;
            }
            else
            {
                i = check(i,temp); 
            }         
               
        }
    }


    void turnAroundAndWattingValue()
    {
        for(int i=0;i<arrSize;i++)
        {        
            turnAroundTime[i] = completionTime[i] - arrivalTime[i];
            waittingTime[i] = turnAroundTime[i] - burstTime[i];
        }
    }

    void printTable()
    {
        System.out.println("\nPID  AT  BT  CT  TAT WT");
        for(int i=0;i<arrSize;i++)
        {        
            System.out.printf("\n%s   %d  %d  %d  %d  %d",process[i],arrivalTime[i],burstTime[i],completionTime[i],turnAroundTime[i],waittingTime[i]);
        }
       
    }

    void printAvgWattingTime()
    {
        float avg = 0.0f;
        for(int i=0;i<arrSize;i++)
        {
            avg+=waittingTime[i];
        }
        avgWatting = avg/arrSize;
        System.out.println("the average watting time is : "+avgWatting);
    }
    
}

class FcfsScheduling 
{
    public static void main(String args[])
    {
        Scanner sc = new Scanner(System.in);
        System.out.print("enter num of process: ");
        int process = sc.nextInt();

        FcfsOperations f1 = new FcfsOperations();

        f1.setData(process);
        System.out.print("\n");

        f1.takeArrivalTime(sc);
        System.out.print("\n");

        f1.takeBurstTime(sc);
        System.out.print("\n");


        f1.completionValue();
        f1.turnAroundAndWattingValue();


        System.out.print("\n");
        f1.printTable();
        
        System.out.print("\n");
        f1.printAvgWattingTime();


        sc.close();
        
    }

}

