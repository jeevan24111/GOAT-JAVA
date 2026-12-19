// package DAY29.01-Deep Dive Lambdas;
import java.util.function.*;

public class deepdiveLambdas {
    public static void main(String[] args) {
        /* as we know that lambdas reduce the amount of code we need to write
          lambdas are used to implement functional interfaces
          functional interfaces are interfaces which have only one abstract method
          functional interfaces can have any number of default and static methods
          functional interfaces can be used as the assignment target for a lambda expression or method reference

          lambda expression types 
          1. no parameter and no return type
            2. no parameter and return type
            3. one parameter and no return type
            4. one parameter and return type
            5. multiple parameters and no return type
            6. multiple parameters and return type
          7. lambda expression with block of code   

             they are
            1.Function->takes only one argument and returns a value
            2.Predicate- takes only one argument and returns a boolean value
            3.Consumer->takes only one argument and returns nothing
            4.Supplier->takes no argument and returns a value 

            function has a method called apply which takes an argument and returns a value
            predicate has a method called test which takes an argument and returns a boolean value
            consumer has a method called accept which takes an argument and returns nothing 
            supplier has a method called get which takes no argument and returns a value
             
        */
        
            Calculator c=new Addition();
            c.additon(5,10,c);


 

            Function<Integer,Integer> f = (a) -> a*a;
            /* takes only one argument and returns a value */
            System.out.println(f.apply(5));

            Predicate<Integer> p = (a) -> a%2==0;
            /* takes only one argument and returns a boolean value */
            System.out.println(p.test(5));

            Consumer<Integer> c1=(a)-> System.out.println(a);
            /* takes only one argument and returns nothing */
            c1.accept(5);    

            Supplier<Integer> s = ()-> 2;
            /* takes no argument and returns a value */
            System.out.println(s.get());

    }

   
    
}
interface  Calculator{
    int additon(int a,int b,Calculator c);

}

class Addition implements  Calculator{
    
        public int additon(int a,int b){
            return a+b;
        }
}
