import java.util.Scanner;

class MaxMin
{
    private int size;
    private int arr[];

    void setData(int arrSize)
    {
        size = arrSize;
        arr = new int[size];
    }

    void takeInput()
    {
        Scanner input = new Scanner(System.in);
        for(int i = 0;i<size;i++)
        {
            System.out.print("enter numm : ");
            arr[i] = input.nextInt();
        }
        input.close();
    }

    int maxElement()
    {
        int max = arr[0];
        for(int i=1;i<size;i++)
        {
            if(arr[i]>=max)
            {
                max = arr[i];
            }
        }
        return max;
    }

    int minElement()
    {
        int min = arr[0];
        for(int i=1;i<size;i++)
        {
            if(arr[i]<=min)
            {
                min = arr[i];
            }
        }
        return min;
    }

    void displayMin()
    {
        int min = minElement();
        System.out.println("the min val is : "+min);
    }

    void displayMax()
    {
        int max = maxElement();
        System.out.println("the max val is : "+max);
    }

    public static void main(String[] arrgs)
    {
        Scanner input = new Scanner(System.in);
        System.out.print("enter size of array : ");
        int size = input.nextInt();
        MaxMin m1 = new MaxMin();
        m1.setData(size);
        m1.takeInput();
        m1.displayMax();
        m1.displayMin();
        input.close();
    }
}

