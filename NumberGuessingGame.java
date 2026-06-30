// Source code is decompiled from a .class file using FernFlower decompiler (from Intellij IDEA).
import java.util.Random;
import java.util.Scanner;

public class NumberGuessingGame {
   public NumberGuessingGame() {
   }

   public static void main(String[] var0) {
      Random var1 = new Random();
      Scanner var2 = new Scanner(System.in);
      int var3 = var1.nextInt(100) + 1;
      int var5 = 0;
      System.out.println("=== Number Guessing Game ===");
      System.out.println("I have selected a number between 1 and 100.");
      System.out.println("Try to guess it!");

      int var4;
      do {
         System.out.print("Enter your guess: ");
         var4 = var2.nextInt();
         ++var5;
         if (var4 > var3) {
            System.out.println("Too high! Try again.");
         } else if (var4 < var3) {
            System.out.println("Too low! Try again.");
         } else {
            System.out.println("Congratulations! You guessed the number.");
            System.out.println("Number: " + var3);
            System.out.println("Attempts: " + var5);
         }
      } while(var4 != var3);

      var2.close();
   }
}
