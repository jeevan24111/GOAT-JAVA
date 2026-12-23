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