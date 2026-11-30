/*
* Question: Basic Method example. Paramiterized Method inside the main method.
* @author: [Kuntal Ojh]
* Date: 13-07-2026
*/


package method;

import java.util.Scanner;

public class method_02 {

  static void hello(String name){
      System.out.println("Hello, " + name + "!");
    }
  public static void main(String[] args){
    Scanner sc = new Scanner(System.in);
    System.out.println("Enter your name: ");
    String name = sc.nextLine();

    hello(name);
    hello("Bob");

    sc.close();
  }
}
