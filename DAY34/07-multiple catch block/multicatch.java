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
}
}