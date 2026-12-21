import java.util.ArrayList;
import java.util.List;
import java.util.function.Consumer;
import java.util.function.Function;

public class methodref {
    public static void main(String[] args) {
        
        /*methods references are used to write in built funcitons as simpler as simple
          like we have System.out.println("hello")
    
          
          we can write this as System.out::println 
          without() at th end
        */

        //   Consumer<String> a1=x->System.out::println;
        // a1.accept("hello");

          List<Integer> s1=new ArrayList<>(List.of(1,2,2,3,4,4,5));
          s1.forEach(System.out::println);

          s1.forEach((Math::abs));


        // Method preference works only for inBuilt FUnction only
    }
    
}
