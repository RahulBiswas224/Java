import java.util.Scanner;
//pending ...
class ChoclateOp
{
    private int pricePerChoco;
    private int totalAmmount;
    private int returnedChoclate;
    private int choclateCount;

    ChoclateOp(int price , int ammount, int returnedChoclate)
    {
        this.pricePerChoco = price;
        this.totalAmmount = ammount;
        this.returnedChoclate = returnedChoclate;
        this.choclateCount  = totalAmmount/pricePerChoco;
    }

    private void countChoclates()
    {
        int tempChocCount = (choclateCount/returnedChoclate);
        // System.out.println(tempChocCount);
        int chocRem = (choclateCount%returnedChoclate);
        // System.out.println(chocRem);

        while (chocRem>0) 
        {
            if(tempChocCount + chocRem >= returnedChoclate)
            {
                tempChocCount++;
                chocRem--;

            }
        }

        if(chocRem>0 && chocRem<returnedChoclate)
        {
            tempChocCount += chocRem;
        }
        
        choclateCount += tempChocCount;

    }

    void showTotalChoclate()
    {
        countChoclates();
        System.out.println("The total choclate count is : "+choclateCount);
    }


}

public class Choclate 
{
    public static void main(String[] args) 
    {
        Scanner sc = new Scanner(System.in);
        System.out.print("Price per choclate : ");
        int price = sc.nextInt();
        System.out.print("Wrapper count : ");
        int returnedChoclate = sc.nextInt();
        System.out.print("Your ammount : ");
        int ammount = sc.nextInt();

        ChoclateOp ch = new ChoclateOp(price, ammount,returnedChoclate);
        ch.showTotalChoclate();
        sc.close();
       
    }

}
