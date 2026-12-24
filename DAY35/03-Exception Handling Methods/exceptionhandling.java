// package DAY35.03-Exception Handling Methods;

public class exceptionhandling {
    public static void main(String[] args) {
            //   !              Exception handling methods
            
            // - getMessage()
            // - toString()
            // - printStackTrace()

            int a=10;
            int b=0;
            try{
                System.out.println("line 1");
                System.out.println(a/b);
                System.out.println("line 2");

            }catch(ArithmeticException e){
                System.out.println(e.getMessage());
                System.out.println(e.toString());
                System.out.println(e.getStackTrace());

        //                 !A. getMessage()
        // Returns the detail message associated with the exception.
        /// by zero

                // !B. toString()
                // Returns the exception class name along with its detail message.
                //java.lang.ArithmeticException: / by zero


            //  !               C. printStackTrace()
            // Prints detailed information about the exception, including:
            // - Exception class
            // - Exception message
            // - Location where the exception occurred
            // - Method calls leading to the exception

                // !Difference
                //! Method	- What it displays
                // getMessage()	-Only exception message
                // toString()	-Exception class + message
                // printStackTrace()-	Detailed exception information and call stack
                // Interview question:- Which method helps identify the line and method where an exception occurred?

                // Answer: printStackTrace().
            }
    }
    
}
