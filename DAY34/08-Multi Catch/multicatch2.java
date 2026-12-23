// package DAY34.08-Multi Catch;

public class multicatch2 {
  public static void main(String[] args) {
    try{
        int a=10;
        int b=0;
        System.out.println(a/b);
    }catch(ArithmeticException | NullPointerException e){
        System.out.println("Problem occured");

        /*If you want to handle multiple unrelated exception types in the same way, Java supports multi-catch.
         You don't need two separate catch blocks if the handling is identical.
        */
    }
  }
}
