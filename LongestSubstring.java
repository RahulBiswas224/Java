import java.util.Scanner;

class LongestSubstringOperations 
{
    private String mainString;
    private String largestSubStr;
    private int lengthOfLargestSubStr;

    LongestSubstringOperations(String usertring)
    {
        this.mainString = usertring;
        this.largestSubStr = "";
        largestSubString();

    }

    void largestSubString()
    {
        String checkStr = "";
        for(int i=0;i<mainString.length();i++)
        {
            if(!isPresentBefore(i,checkStr))
            {
                checkStr += mainString.charAt(i);
                // System.out.println(checkStr);
                lengthOfLargestSubStr++;
            }
            else
            {
                if(isRepeatedOnce(i))
                {
                    checkStr = "";
                    checkStr += mainString.charAt(i);
                    System.out.println(checkStr);
                    lengthOfLargestSubStr = 1;

                }
            }
        }
        largestSubStr = checkStr;
    }

    
    boolean isRepeatedOnce(int idx)
    {
        int count = 0;
        for(int i=0;i<idx;i++)
        {
            // System.out.println("isnot"+checkString.charAt(i));

            if(mainString.charAt(i) == mainString.charAt(idx))
            {
                count++;
            }
        }

        if(count>1)
        {
            return false;
        }
        else
        {
            return true;
        }
    }

    boolean isPresentBefore(int idx,String checkString)
    {
        boolean answer = false;
        for(int i=0;i<checkString.length();i++)
        {
            // System.out.println("isnot"+checkString.charAt(i));

            if(checkString.charAt(i) == mainString.charAt(idx))
            {
                answer = true;
                break;
            }
        }

        return answer;
    }


    void showLargestSubStr()
    {
        // largestSubStr();
        System.out.println("The largest substr is : "+largestSubStr);
        System.out.println("The largest substr length is : "+lengthOfLargestSubStr);

    }

}



class LongestSubstring 
{
    public static void main(String[] args) 
    {
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter the String : ");
        String useString = sc.nextLine();

        LongestSubstringOperations ls = new LongestSubstringOperations(useString);
        // ls.largestSubString();
        ls.showLargestSubStr();
        sc.close();

    }
}


// import java.util.Scanner;

// class LongestSubstringOperations 
// {
//     private String mainString;
//     private String largestSubStr;
//     private int lengthOfLargestSubStr;

//     LongestSubstringOperations(String usertring)
//     {
//         this.mainString = usertring;
//         this.largestSubStr = "";
//         largestSubString();

//     }

//     void largestSubString()
//     {
//         String checkStr = "";
//         for(int i=0;i<mainString.length();i++)
//         {
//             if(!isPresentBefore(i,checkStr))
//             {
//                 checkStr += mainString.charAt(i);
//                 System.out.println(checkStr);
//                 lengthOfLargestSubStr++;
//             }
//             else
//             {
//                 if(isRepeated(i, checkStr))
//                 {
//                     continue;
//                 }
//                 else
//                 {
//                     lengthOfLargestSubStr = 0;
//                     checkStr = "";
//                     checkStr += mainString.charAt(i);
//                 }
//             }
//         }
//         largestSubStr = checkStr;
//     }

    
//     boolean isRepeated(int idx,String checkString)
//     {
//         boolean answer = false;
//         for(int i=0;i<checkString.length();i++)
//         {
//             // System.out.println("isnot"+checkString.charAt(i));

//             if(checkString.charAt(i) == mainString.charAt(idx))
//             {
//                 answer = true;
//                 break;
//             }
//         }

//         return answer;
//     }

//     boolean isPresentBefore(int idx,String checkString)
//     {
//         boolean answer = false;
//         for(int i=0;i<checkString.length();i++)
//         {
//             // System.out.println("isnot"+checkString.charAt(i));

//             if(checkString.charAt(i) == mainString.charAt(idx))
//             {
//                 answer = true;
//                 break;
//             }
//         }

//         return answer;
//     }


//     void showLargestSubStr()
//     {
//         // largestSubStr();
//         System.out.println("The largest substr is : "+largestSubStr);
//         System.out.println("The largest substr length is : "+lengthOfLargestSubStr);

//     }

// }



// class LongestSubstring 
// {
//     public static void main(String[] args) 
//     {
//         Scanner sc = new Scanner(System.in);
//         System.out.print("Enter the String : ");
//         String useString = sc.nextLine();

//         LongestSubstringOperations ls = new LongestSubstringOperations(useString);
//         // ls.largestSubString();
//         ls.showLargestSubStr();
//         sc.close();

//     }
// }
