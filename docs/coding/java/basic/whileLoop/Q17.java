/*
* Question: Print all prime numbers between 1 and 100.
* @author: [Kuntal Ojh]
* Date: 13-07-2026
*/

public class Q17 {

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
    int n = 1;
    while(n<=100){
      if(isPrime(n)){
        System.out.println(n);
      }
      n++;
    }
  }
}
