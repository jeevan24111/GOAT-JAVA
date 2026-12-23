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
            }
}
