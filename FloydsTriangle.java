import java.util.Scanner;

class FloydsTriangleOperations
{
    private int height;

    FloydsTriangleOperations(int rows)
    {
        height = rows;
    }

    void floydsPattern()
    {
        int increment = 1;
        for(int i=0;i<height;i++)
        {
            for(int j=0;j<=i;j++)
            {
                System.out.print(i+increment++);

            }
            increment--;
            System.out.println("");
        }
    } 
}


public class FloydsTriangle 
{
    public static void main(String[] args) 
    {
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter no rows : ");
        int rows = sc.nextInt();
        FloydsTriangleOperations ftiangle = new FloydsTriangleOperations(rows);
        ftiangle.floydsPattern();
        for(String arg : args)
        {
            System.out.println(arg);
        }
        sc.close();
    }

}
