// package DAY34.07-catch variables;

public class CatchVariables {
      public static void main(String[] args) {
            /*  catch (ArithmeticException e) {
            sout(e);
                    TODO: handle exception
                }
      */
                try{
                    int a=10;
                    int b=0;
                    System.out.println(a/b);

                }catch(ArithmeticException e){
                    System.out.println(e.getMessage());
                    System.out.println(e.toString());
                    e.printStackTrace();
                
                }
                /*
                 ArithmeticException is the exception type.
e is a reference variable holding the exception object

                Method Purpose
                getMessage() Returns the exception message
                toString() Returns exception class name and message
                printStackTrace() Prints exception details and call stack
                For example, getMessage() 
                */
            }
}
