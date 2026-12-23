// package DAY34.09-Finall Block;

public class finalblock {
    public static void main(String[] args) {
        try{
            int a=10;
            int b=0;
            System.out.println(a/b);
        }catch(ArithmeticException e){
            System.out.println(e.getMessage());
        }finally{
            System.out.println("hurray i executed");

        }
        /*The finally block contains cleanup code that normally executes whether an exception occurs or not.
Example:

                    When is finally useful?
                    Closing resources.
                    Releasing locks.
                    Cleaning up temporary resources.
                    Performing necessary cleanup after an operation.
                    Important: finally normally executes, but there are exceptional circumstances where it may not, such as abrupt JVM termination
                    */

                //                     Difference between try, catch and finally
                // Block Purpose
                // try Contains risky code
                // catch Handles matching exceptions
                // finally Performs cleanup
                // Memory trick:
                // Try = Attempt.
                // Catch = Handle.
                // Finally = Cleanup.
}
}