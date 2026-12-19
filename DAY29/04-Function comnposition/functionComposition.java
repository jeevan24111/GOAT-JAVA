// package DAY29.04-Function comnposition;

import java.util.function.Function;
import java.util.stream.Gatherer.Integrator;

public class functionComposition {
    public static void main(String[] args) {
        /*fnction composition
        which invloves andThen and compose functions
        
        which means
           andThen is ->g(f(x)) solves f(x) first and them solves g(x)

           in compose()->f(g(x)) solves g(x_ first and then solves f(x))
        */

           Function<Integer,Integer> add=x->x+3;  //f(x)
           Function<Integer,Integer> mul=x->x*3;  //g(X)

           System.out.println(add.andThen(mul).apply(5));

           //solves g(x) first and then f(x)


           //2.compose

           Function<Integer,Integer> sub=x->x-4;   //f(x)
           Function<Integer,Integer> mul1=x->x*5;// g(x)

           System.out.println(sub.compose(mul1).apply(6));

        }
    
}
