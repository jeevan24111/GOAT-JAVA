public class nestedtrycatch{
    public static void main(String[] args){
        //!When we write a try-catch block inside another try-catch block, it is called nested try-catch.
        try{
            System.out.println("system 1 ");
            try{
                int a=10;
                int b=20;
                System.out.println(a/b );

            }catch(ArithmeticException e){
                System.out.println(e.getMessage());
            }
        }catch(Exception e){
            System.out.println(e.getMessage());
        }

        /*
                    How does it work?
        1. The outer try starts.
        2. The inner try executes.
        3. 10 / 0 causes an ArithmeticException.
        4. The inner catch handles the exception.
        5. Execution continues inside the outer try.
        6. The outer catch does not execute because the exception was already handled.
        */


//    !     Why should we avoid unnecessary nested try-catch?
// ! Your notes mention: Avoid Nested-try (X).

                    // This means we should avoid unnecessary nesting because:
                    // - Code becomes difficult to understand.
                    // - Debugging becomes complicated.
                    // - Maintaining code becomes harder.
                    // However, nested try-catch is not wrong. It is useful when different operations need separate exception handling.

// !Remember: Use nested try-catch only when there is a genuine need for separate handling.
    }
}
    