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
        //  This creates an exception object. Normally, the JVM creates and throws this object when it detects the illegal integer division.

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

            //          What happens?
            // main() calls methodA().
            // methodA() calls methodB().
            // methodB() causes an ArithmeticException.
            // JVM looks for a matching handler in methodB().
            // If not found, it checks the calling method methodA().
            // Then it checks main().
            // This process is called exception propagation or stack unwinding.
            // If no matching handler is found anywhere in the call stack, the exception reaches the default handler.
            // The default handler generally:
            // Displays the exception name.
            // Displays the exception message.
            // Prints the stack trace.
            // Terminates the affected thread.
            // Memory trick
            // Exception travels from the method where it occurred towards its caller.
            // methodB → methodA → main → Default Handler
    }

   
}
