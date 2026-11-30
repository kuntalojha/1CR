/*
* Question: Find and print the sum of the Fibonacci series up to n terms.
* @author: [Kuntal Ojh]
* Date: 13-07-2026
*/


import java.util.Scanner;
public class Q20 {
   public static void main(String[] var0) {
      Scanner sc = new Scanner(System.in);
      System.out.print("Enter the number of terms: ");
      int n = sc.nextInt();
      int first = 0, second = 1, next = 0, sum = 0;
      while(n>0){
         sum = sum + first;
         next = first + second;
         first = second;
         second = next;
         n--;
      }
      System.out.println("Sum of Fibonacci serise " + sum);
      sc.close();
   }
}
