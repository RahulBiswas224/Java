// cpu fifo page replacement algorithm using java(object oriented programing) .....

// importing the nesessary classes .....
import java.util.Scanner;

// creating class for object .....
class FifoCpuAlgoOperations
{
    // defining states of the object 
    private String refString;
    private int refStrLength;
    private int frameNum;
    private int refArr[];
    private int frameArr[];
    private int hit;
    private int miss;
    private float hitRatio;
    private float missRatio;

    // parameterized constructor for assinging values of states 
    FifoCpuAlgoOperations(String userString , int userFrameNum)
    {
        refString = userString;
        frameNum = userFrameNum;
        refStrLength = refString.length();
        refArr = new int[refStrLength];
        frameArr = new int[frameNum];
        setterFrameArr();

    }

    // initializing frame array with -1 
    void setterFrameArr()
    {
        for(int i=0;i<frameNum;i++)
        {
            frameArr[i] = -1;
        }
    }

    // method to convert user entered string reference  to int array 
    void refStringToIntArr()
    {
        char refCharArr[] = refString.toCharArray();
        for(int i=0;i<refStrLength;i++)
        {
            refArr[i] = refCharArr[i] - '0';

        }
        refCharArr = null;
    }

    // method to determine whether the num is present in sequence in string reference .....
    boolean isPresent(int idx)
    {
        boolean result = false;
        for(int i=0;i<frameNum;i++)
        {
            if(frameArr[i] == refArr[idx])
            {
                result = true;
                break;
            }          
        }
        return result;
    }
 
    // metgod for opr calculation algorithm .....
    void fifoAlgo()
    {
        refStringToIntArr();
        int replaceIdx = 0;
        for(int i = 0;i<refStrLength;i++)
        {
            if(isPresent(i))
            {
                hit++;
            }
            else
            {

                if(replaceIdx>frameNum-1)
                {
                    replaceIdx = 0;
                }

                frameArr[replaceIdx++] = refArr[i];
                miss++;
            }       

            showFrameSequence();
        }
        
        hitRatio = ((float)hit/refStrLength)*100;
        missRatio = ((float)miss/refStrLength)*100;
        refArr = null;
        frameArr = null;

    }

    // method for showing opr sequences .....
    void showFrameSequence()
    {

        for(int i=0;i<frameNum;i++)
        {
            System.out.print(frameArr[i]+"\t");    
        }
        System.out.println("\n");

    }


    // method for showing page hit and its ratio .....
    void displayPageHit()
    {
        System.out.println("The page hit count is : "+hit);
        System.out.println("The page hit ratio is : "+hitRatio);
    }

    // method for showing page miss and its ratio .....
    void displayPageMiss()
    {
        System.out.println("The page miss count is : "+miss);
        System.out.println("The page miss ratio is : "+missRatio);
    }

}


class FifoCpuAlgo
{
    public static void main(String[] args)
    {
        // creating scannner object .....
        Scanner sc = new Scanner(System.in);

        // the fifo page replacement algorithm.....
        System.out.println("\nThe First in first out page replacement algorithm ..... ");

        // taking user inputs ......
        System.out.print("\nEnter num of String reference : "); 
        String usereString = sc.nextLine();
        System.out.print("Enter num of frames : ");   
        int userFrameNum = sc.nextInt();

        // creating object for OppPageRepAlgoOperations class .....
        FifoCpuAlgoOperations opr = new FifoCpuAlgoOperations(usereString,userFrameNum);

        // printing the sequence of the optimal page replacement algorithm .....
        System.out.println("\nThe sequence is : \n");

        // calling the methods of that object class .....
        opr.fifoAlgo();
        opr.displayPageHit();
        opr.displayPageMiss();

        // closing the scanner object .....
        sc.close();
    }
}