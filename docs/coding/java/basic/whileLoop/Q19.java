/*
* Question: Print the Fibonacci series up to n terms.
* @author: [Kuntal Ojh]
* Date: 13-07-2026
*/


import java.util.Scanner;
public class Q19 {
   public static void main(String[] var0) {
      Scanner sc = new Scanner(System.in);
      System.out.print("Enter the number of terms: ");
      int n = sc.nextInt();
      int first = 0, second = 1, next = 0;
      while(n>0){
         System.out.println(first);
         next = first + second;
         first = second;
         second = next;
         n--;
      }
      sc.close();
   }
}
