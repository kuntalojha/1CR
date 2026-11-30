/*
* Question: Check whether the given number is a prime number.
* @author: [Kuntal Ojh]
* Date: 13-07-2026
*/

import java.util.Scanner;

public class Q18 {

    static boolean isPrime(int num){
      int i=2;
      while(num>i){
        if (num%i==0) {
          return false;
        }
        i++;
      }
      return true;
    }
  public static void main(String[] args){
    Scanner sc = new Scanner(System.in);
    System.out.println("Enter a number:");
    int num = sc.nextInt();

    if (isPrime(num)) {
      System.out.println(num + " is a prime number");
    }
    sc.close();
  }
}
