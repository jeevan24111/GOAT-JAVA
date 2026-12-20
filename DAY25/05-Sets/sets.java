// package DAY25.05-Sets;

import java.util.HashSet;
import java.util.Set;

public class sets {
        public static void main(String[] args) {
            /*sets store unique values and does not allow duplication of values */
       
            Set<Integer>s1=new HashSet<>();
            s1.add(2);
            s1.add(2);
            s1.add(5);
            System.out.println(s1);

            s1.remove(5);
            System.out.println(s1);
        }

        // hashSet()->does not give order
        //linkedhashset ()->preserves insertion order
        ///treeSet()->stores element in tree order

}
