// package DAY34.05-How to handle exception;

public class handlingException {
    public static void main(String[] args) {
        /*
          A.try block
          ->this block contains risky code that might throw an exception

        
        */

        //   try{
        //     int a=10;
        //     int b=0;
        //     System.out.println(a/b);
        //   }


        //B.catch block
        
// The catch block handles a matching exception thrown from the try block.

// Important: If an exception occurs inside the try block, the remaining statements in that try block are skipped. Control moves to a matching catch block.
          try{
            int a=10;
            int b=0;
            System.out.println(a/b);

            System.out.println("execution  remaining stopped");
          }        catch(ArithmeticException e){
            System.out.println(e.getMessage());
            System.out.println("can't divide by zero");
            System.out.println("stopped");
    }
}
}