// package DAY29.05-pipelining;

import java.util.function.Function;

public class pipelining {
public static void main(String[] args) {
    /*pipelining of all function */

    Function<Integer,Integer> k=
        ((Function<Integer,Integer>)x->x+4)
        .andThen(x->x+56)
        .andThen(x->4+x*x);

        System.out.println((k.apply(56)));
    

}}
