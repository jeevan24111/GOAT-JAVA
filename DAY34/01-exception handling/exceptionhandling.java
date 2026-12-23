// package DAY34.01-exception handling;

public class exceptionhandling {
    public static void main(String[] args) {
        //! 1.what is exception handling

        /*imagine you are using bank account and 
          you try to withfraw 5000, but you accn has only 2000
           user enter invalid input 

        */

           int a=10;
           int b=0;
        //    System.out.println(a/b);
        System.out.println("Program compilied");

        //!2.Why do we need exception handling

            // if we do not handle exception on going program execution then,program flow is stopped and next stpes not executed

        //             Imagine you are using a banking application.
        // You try to withdraw ₹5,000, but your account has only ₹2,000.
        // Or imagine:
        // A user enters an invalid input.
        // A program tries to open a file that doesn't exist.
        // A program divides a number by zero.
        // These situations can cause problems during program execution.
        // An exception is an abnormal event that occurs during program execution and disrupts the normal flow of instructions.

            try{
                int b1=20;
                int c=0;

                System.out.println(b1/c);
            }catch(ArithmeticException e){
                System.out.println("cnnot divide by zero");
                System.out.println(e.getMessage());
            }

            System.out.println("program execution stopped");

            //!Main Goals of exception handling
            // Prevent unexpected program termination where recovery is possible.
            // Maintain the normal flow of the program.
            // Make debugging easier.
            // Improve user experience by showing meaningful error messages.
            // Important: Exception handling cannot guarantee that every program will continue. Some errors are not safely recoverable.


            //!3.errors vs exception 
            //   !Throwable->base class for java errors and exception


            //! A ERROR
            // Error generally represents a serious problem that an application normally should not try to recover from.
              
            //!1.outOfMemoryError


    }
    
}
