// package DAY35.02-Exception Hierarchy;
import java.io.FileReader;
import java.io.IOException;
public class hierarchy {
    public static void main(String[] args) {
        /*
          Java has a predefined hierarchy for handling errors and exceptions.
                    Throwable
                    Parent class of Error and Exception
                        Error
                        Serious JVM/system problems
                        - OutOfMemoryError
                        - StackOverflowError


                        Exception
                        Conditions applications may handle
                        Checked
                        - IOException
                        - SQLException
                        - ClassNotFoundException
                        Unchecked
                        - RuntimeException
                        - NullPointerException
                        - ArithmeticException
        */

                        /*
                          A. Throwable
Throwable is the parent class of both Error and Exception.
                        */


            /*
    !Throwable
   |
   |--- Error
   |
   |---  Exception
             */

   //!B. Error-An Error represents a serious problem, usually related to the JVM or system.

//  !  1. StackOverflowError

//! Occurs when the call stack becomes full, commonly because of infinite recursion.
            // display();

        
        //!2. OutOfMemoryError

                // Occurs when the JVM cannot allocate the required memory.

                // Important: Errors are generally not conditions that normal application code should try to recover from.


      //!  C. Exception
            //      An Exception represents an abnormal condition that an application may be able to handle.

                // Exceptions are divided into two major categories.
                // 1. Checked exceptions
                // Checked exceptions are checked by the compiler.

                // You must either:
                // - Handle them using try-catch, or
                // - Declare them using throws.


                    //                 Examples:
                    // Exception	Meaning
                    // IOException	Input/output operation failure
                    // SQLException	Database operation failure
                    // ClassNotFoundException	Requested class cannot be found


                    // !IOException
                        try{
                            FileReader fr=new FileReader("abc.txt");
                        }catch(Exception e){
                            System.out.println(e.getMessage());

                            // The compiler requires us to handle or declare this checked exception.
                        }

                        /*
                        
                        
                                                2. Unchecked exceptions
                        Unchecked exceptions are not checked by the compiler.

                        They generally occur at runtime.

                        Examples:
                        Exception	Meaning
                        NullPointerException	Using a null reference incorrectly
                        ArithmeticException	Invalid arithmetic operation
                        IndexOutOfBoundsException	Accessing an invalid index
                        IllegalArgumentException	Passing an invalid argument
                        IllegalStateException	Calling a method in an invalid state
                        ClassCastException	Invalid type casting
                            */

                        int c=10;
                        int d=0;
                        // System.out.println(c/d);


                        // the compiler allows this code, but it causes ArithmeticException at runtime.
                        /*
                        
    !Checked vs unchecked exceptions
                !Checked	   -!Unchecked
                Checked by compiler-	Not checked by compiler
                Must catch or declare	-No requirement to catch or declare
                Usually external conditions-	Often programming mistakes or invalid operations
                IOException-	NullPointerException
                SQLException-	ArithmeticException


                            Memory trick:
            - Checked = Compiler checks.
            - Unchecked = Compiler doesn't require handling.
                    
            */                    
    }

    static void display(){
        // tackOverflowError
        display();
    }
}
