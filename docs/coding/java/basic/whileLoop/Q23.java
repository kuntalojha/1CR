/*
* Question: Print all numbers between a and b that are divisible by 7.
* @author: [Kuntal Ojh]
* Date: 13-07-2026
*/


import java.util.Scanner;
public class Q23 {
   public static void main(String[] var0) {
      Scanner sc = new Scanner(System.in);
      System.out.print("Enter the starting  number : ");
      int start = sc.nextInt();
      int end = sc.nextInt();
     
      while (start<=end) {

         if (start%7==0) {
            System.out.println(start);
         }
         start++;
      }
      sc.close();
   }
}
