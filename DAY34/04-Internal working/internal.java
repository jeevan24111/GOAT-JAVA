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
            /*
              happens internally?
            JVM executes the division statement.
            It detects integer division by zero.
            JVM creates an ArithmeticException object.
            The exception is thrown.
            JVM searches for an appropriate exception handler.
            If no handler is found, the default exception handler terminates the thread and prints an error and stack trace.
            The important point is that an exception is an object in Java.  
            */

         
    }

   
}
