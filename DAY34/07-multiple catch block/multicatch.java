// package DAY34.07-multiple catch block;

public class multicatch {
    public static void main(String[] args) {
        try{
            int a=10;
            int b=0;
            System.out.println(a/b);
    }catch(ArithmeticException e){
        System.out.println("/ by zero error");
        System.out.println(e.getMessage());
    }catch(ArrayIndexOutOfBoundsException e){
        System.out.println(e.getMessage());
    }catch(Exception e){
        System.out.println(e.getLocalizedMessage());
    }

    /*
     Sometimes a program can produce different exceptions.
     public class Main {
    public static void main(String[] args) {

        try {
            int[] numbers = {10, 20, 30};

            System.out.println(numbers[5]);
        }
        catch (ArithmeticException e) {
            System.out.println("Arithmetic problem");
        }
        catch (ArrayIndexOutOfBoundsException e) {
            System.out.println("Invalid array index");
        }
        catch (Exception e) {
            System.out.println("Some other exception");
        }
    }
}
    Because accessing index 5 in an array of length 3 causes ArrayIndexOutOfBoundsException.
Important rule: Put more specific exceptions before more general exceptions.


    catch (Exception e) {
}
catch (ArithmeticException e) {
}
  Because Exception already catches ArithmeticException. The second catch becomes unreachable.
    */
}
}