/*
* Question: Print the cube of each number from 1 to n.
* @author: [Kuntal Ojh]
* Date: 13-07-2026
*/


import java.util.Scanner;
public class Q22 {
   public static void main(String[] var0) {
      Scanner sc = new Scanner(System.in);
      System.out.print("Enter the number : ");
      int num = sc.nextInt();
      int i = 1;
      while (i<=num) {

        System.out.println(i*i*i);
        i++;
      }
      sc.close();
   }
}
