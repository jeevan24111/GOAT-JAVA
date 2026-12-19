// package DAY29.06-MethodRef+compositon;

import java.util.function.Function;

public class methodrefpluscomposition {
   public static void main(String[] args) {
    /*methd reference with composition */

    Function<String,String>k1=String::toUpperCase;
    Function<String,Integer>k2=String::length;
    Function<String,Integer>k3=k1.andThen(k2);

    System.out.println(k3.apply("helloooo"));
   }

}
