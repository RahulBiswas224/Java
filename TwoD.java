import java.util.Scanner;

class TwoD
{
    private int arr[][];
    private int row,column;

    void setData(int rows,int cols)
    {
        row = rows;
        column = cols;
        arr = new int[row][column];
    } 

    void takeElement()
    {
        Scanner sc = new Scanner(System.in);
        System.out.println("\nenter elements one by one ::\n");
        for(int i=0;i<row;i++)
        {
            for(int j=0;j<column;j++)
            {
                System.out.print("enter value : ");
                arr[i][j]=sc.nextInt();
            }
        }
        sc.close();

    }

    void display()
    {
       for(int i=0;i<row;i++)
        {
            for(int j=0;j<column;j++)
            {
                System.out.print(arr[i][j]);
               
            }
            System.out.println();
        } 
    }

   
    public static void main(String args[])
    {
        Scanner sc = new Scanner(System.in);
        System.out.print("enter rows : ");
        int rows = sc.nextInt();
        System.out.print("enter column :");
        int cols = sc.nextInt();

        TwoD twod1 = new TwoD();
        twod1.setData(rows,cols);
        twod1.takeElement();
        twod1.display();
        sc.close();

    }
}

