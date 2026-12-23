// package DAY34.09-Finall Block;

public class finalblock {
    public static void main(String[] args) {
        try{
            int a=10;
            int b=0;
            System.out.println(a/b);
        }catch(ArithmeticException e){
            System.out.println(e.getMessage());
        }finally{
            System.out.println("hurray i executed");

        }
    }
}
