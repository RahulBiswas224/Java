import BrainStar.SwapWithoutThirdVariable;


public class Test 
{
    public static void main(String[] args) 
    {
        SwapWithoutThirdVariable swap = new SwapWithoutThirdVariable();
        swap.arithmeticOpe(10, 20);
        swap.bitwiseXOR(10, 40);
    }
    
}

// Source code is decompiled from a .class file using FernFlower decompiler.
package BrainStar;

public class SwapWithoutThirdVariable {
   public SwapWithoutThirdVariable() {
   }

   public void arithmeticOpe(int var1, int var2) {
      System.out.println("Before swap by arithmetic operation (num1 = " + var1 + " num2 = " + var2 + ")");
      var1 += var2;
      var2 = var1 - var2;
      var1 -= var2;
      System.out.println("Before swap by arithmetic operatio (num1 = " + var1 + " num2 = " + var2 + ")");
   }

   public void bitwiseXOR(int var1, int var2) {
      System.out.println("Before swap by bitwiseXOR (num1 = " + var1 + " num2 = " + var2 + ")");
      var1 += var2;
      var2 = var1 - var2;
      var1 -= var2;
      System.out.println("Before swap by bitwiseXOR (num1 = " + var1 + " num2 = " + var2 + ")");
   }
}
