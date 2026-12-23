// package DAY34.04-Internal working;

public class internal {
     static void MethodB(){
        int c=10;
        int d=-0;
        System.out.println(c/d);
    
    }

    static void MethodA(){
        MethodB();
    }
    public static void main(String[] args) {
        //!4.HOW does an exception occur internally

         int a=10;
        //  int b=0;
        //  System.out.println(a/b);

         /*
         
         
         */

         ArithmeticException e= new ArithmeticException("/ by zero");
         System.out.println(e);

         //!5.What is DEfault Exception handling


            MethodA();

         
    }

   
}
