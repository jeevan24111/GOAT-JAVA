// package DAY35.04-Custom Exception ;

public class customexception {
    public static void main(String[] args) {
        /* 
                Custom exceptions
        What is a custom exception?
        Java already provides built-in exceptions such as:
        - ArithmeticException
        - NullPointerException
        - IOException
        But sometimes our application needs its own exception.

        Creating our own exception class is called a custom exception or user-defined exception.
        Example: Invalid age exception
        Imagine an application where a person must be at least 18 years old to register.

    We want to throw an exception if the age is below 18.
    
    */

        //! Step 1: Create a custom exception class.
        // !Step 2: Use the custom exception.
        try{
            checkAge(11);
        }catch(Exception e){
            System.out.println(e.getMessage());
        }

        /*
          Understand the execution
                1. main() calls checkAge(16).
                2. The condition age < 18 becomes true.
                3. A custom exception object is created.
                4. throw throws that exception.
                5. The method stops its normal execution.
                6. The exception reaches the matching catch block.
                7. The catch block prints the message.
                Important: throw vs throws
                These two keywords are very important for interviews.


                Important: throw vs throws
                These two keywords are very important for interviews.

                throw

                Used to actually throw an exception object.
                throw new InvalidAgeException("Invalid age");


                throws

            Used in a method declaration to indicate that the method may pass an exception to its caller.
            static void checkAge(int age)
                    throws InvalidAgeException {


                    throw	throws
Used inside method body	Used in method declaration
Throws an exception object	Declares possible exceptions
Followed by an exception object	Followed by exception class names
}


                        !Checked custom exception:
                        class MyException extends Exception {
                            MyException(String msg) {
                                super(msg);
                        }
}
            !Unchecked custom exception:
                class MyException extends RuntimeException {
    MyException(String msg) {
        super(msg);
    }

    Remember:
- extends Exception = Checked custom exception.
- extends RuntimeException = Unchecked custom exception.
}
                        */
    }

    
    static void checkAge(int age)
    throws InvalidAgeException{
        if(age<18){
            throw new InvalidAgeException("age must be >18");
        }
    }
    
}

class InvalidAgeException extends  Exception{
    public InvalidAgeException(String msg){
        super(msg);
    }
}
/*
        Explanation:
        - InvalidAgeException is our custom exception.
        - extends Exception makes it a checked exception.
        - The constructor receives an error message.
        - super(msg) passes that message to the parent Exception class.
*/
