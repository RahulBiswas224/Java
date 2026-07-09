import java.util.Scanner;

class Operetions
{
    private int arr[];
    private int arrSize;

    void setData(int size)
    {
        arr = new int[size];
        arrSize = size;
    }

    void takeData()
    {
        Scanner sc = new Scanner(System.in);
        for(int i=0;i<arrSize;i++)
        {
            System.out.print("enter number : ");
            arr[i] = sc.nextInt();
        }
        sc.close();
    }

    void reverse()
    {
        int i = 0,j = arrSize - 1;
        while (i<j) 
        {
            int temp = arr[i];
            arr[i] = arr[j];
            arr[j] = temp;
            i++;
            j--;
        }
    }

    void showOrignalArray()
    {
        for(int i=0;i<arrSize;i++)
        {
            System.out.print(arr[i]+"\t");
        }
    }

    void showReverseArray()
    {
        for(int i=0;i<arrSize;i++)
        {
            System.out.print(arr[i]+"\t");
        }
    }


}

class ReverseArray 
{
    public static void main(String args[])
    {
        Scanner sc = new Scanner(System.in);
        System.out.print("enter size of array : ");
        int size = sc.nextInt();
        Operetions op = new Operetions();
        op.setData(size);
        op.takeData();
        System.out.println("\nThe orignal array is : ");
        op.showOrignalArray();
        op.reverse();
        System.out.println("\nThe reversed array is : ");
        op.showReverseArray();
        sc.close();

    }

}
