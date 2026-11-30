public class test {

  static void oddNumber(int n) {
    if(n%2!=0){
      System.out.println(n + " is an odd number.");
    }else{
      System.out.println(n + " is not an odd number.");
    }
  }
  static void evenNumber(int n) {
    if(n%2==0){
      System.out.println(n + " is an even number.");
    }else{
      System.out.println(n + " is not an even number.");
    }
  }


  public static boolean isEven(int n) {
    return n % 2 == 0;
  }

  public static void main(String[] args) {
    oddNumber(5);
    evenNumber(4);
  }
}
