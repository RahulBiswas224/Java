// cpu least recently used page replacement algorithm using java(object oriented programing) .....

// importing the nesessary classes .....
import java.util.Scanner;

// creating class for object .....
class LeastRecUsedAlgoOperations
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
    LeastRecUsedAlgoOperations(String userString , int userFrameNum)
    {
        this.refString = userString;
        this.frameNum = userFrameNum;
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
            // refArr[refStrLength+i] = refArr[i];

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

    // method to determine whether a num is again present in checking the reference string for finding 
    // the proper next sequence .....
    boolean isPresentAgain(int startIdx , int endIdx)
    {
        boolean result = false;
        for(int i=startIdx;i>endIdx;i--)
        {
            if(refArr[i] == refArr[endIdx])
            {
                result = true;
                break;
            }          
        }
        return result;
    }

    // method for finding proper position for replacement in next sequence .....
    int findPosOfReplace(int posArr[])
    {
        int idx = 0;
        for(int i=0;i<frameNum;i++)
        {
            if(posArr[frameNum-1] == frameArr[i])
            {
                idx = i;
                break;
            }
        }    
        return idx;
    }
 
    // metgod for opr calculation algorithm .....
    void lruAlgo()
    {
        refStringToIntArr();
        int posArr[] = new int[frameNum];
        int j = 0;
        for(int i = 0;i<refStrLength;i++)
        {
            if(isPresent(i))
            {
                hit++;
            }
            else
            {
                if(j<frameNum)
                {
                    frameArr[j++] = refArr[i];
                 
                }
                else 
                {
                    int k=0;
                    for(int c = i-1;c>=0;c--)
                    {
                        if(isPresent(c) && !isPresentAgain(i-1,c))
                        {
                            posArr[k++]=refArr[c];
                        }
                    }   
                    
                    frameArr[findPosOfReplace(posArr)]=refArr[i];
                }
                miss++;
            }
            showFrameSequence();
        }
        hitRatio = ((float)hit/refStrLength)*100;
        missRatio = ((float)miss/refStrLength)*100;
        posArr = null;
        frameArr = null;
        refArr = null;
        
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


    // method for shoeing page hit and its ratio .....
    void displayPageHit()
    {
        System.out.println("The page hit count is : "+hit);
        System.out.println("The page hit ratio is : "+hitRatio);
    }

    // method for shoeing page miss and its ratio .....
    void displayPageMiss()
    {
        System.out.println("The page miss count is : "+miss);
        System.out.println("The page miss ratio is : "+missRatio);
    }

}


class LeastRecUsedAlgo 
{
    public static void main(String[] args)
    {
        // creating scannner object .....
        Scanner sc = new Scanner(System.in);

        // the lru page replacement algorithm.....
        System.out.println("\nThe Least Recently Used page replacement algorithm ..... ");

        // taking user inputs ......
        System.out.print("\nEnter num of String reference : "); 
        String usereString = sc.nextLine();
        System.out.print("Enter num of frames : ");   
        int userFrameNum = sc.nextInt();

        // creating object for OppPageRepAlgoOperations class .....
        LeastRecUsedAlgoOperations opr = new LeastRecUsedAlgoOperations(usereString,userFrameNum);

        // printing the sequence of the optimal page replacement algorithm .....
        System.out.println("\nThe sequence is : \n");

        // calling the methods of that object class .....
        opr.lruAlgo();
        opr.displayPageHit();
        opr.displayPageMiss();

        // closing the scanner object .....
        sc.close();
    }
}

