// package DAY29.01-Deep Dive Lambdas;
import java.util.function.*;
import java.util.*;

public class Lambdasprimitive {
    public static void main(String[] args){
        /*
           as we know that lambdas are objects and they are instances of functional interfaces

           lambdas for primitive data types are used to reduce the overhead of boxing and unboxing of primitive data types

              problem we faced before using lambdas for primitive data types was that we had to use wrapper classes for primitive data types which caused overhead of boxing and unboxing of primitive data types
              

           how autoboxing an unboxing works in lambdas for primitive data types
           when we use lambdas for primitive data types the compiler automatically boxes and unboxes the primitive data types to their wrapper classes and vice versa

           when we use lambdas for primitive data types we can use the following functional interfaces
           1. IntFunction->takes only one int argument and returns a value
           2. IntPredicate->takes only one int argument and returns a boolean value
           3. IntConsumer->takes only one int argument and returns nothing  
           4. IntSupplier->takes no argument and returns an int value

           
        */

           IntFunction<Integer> f = (a) -> a*a;
              /* takes only one int argument and returns a value */
              System.out.println(f.apply(5));

              IntPredicate p=(a)->a%2==0;
              /* takes only one int argument and returns a boolean value */
              System.out.println(p.test(10));

              IntConsumer c=(a)->System.out.println(a);
              /* takes only one int argument and returns nothing */
              c.accept(5);
              IntSupplier s=()->2;
              /* takes no argument and returns an int value */
              System.out.println(s.getAsInt());

              /*in how we can see that autoboxing and unboxing works in lambdas for primitive data types
                 solves the problem of overhead of boxing and unboxing of primitive data types
                 lambdas for primitive data types are used to reduce the overhead of boxing and unboxing of primitive data types

              
              */
    }
    
}
