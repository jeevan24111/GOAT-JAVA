// package DAY25.04-Queue and Stack;

import java.util.Iterator;
import java.util.LinkedList;
import java.util.List;
import java.util.Queue;
import java.util.Stack;

public class LastNote {
    public static void main(String[] args) {
        /*
         1.vector->it is not used now coz it is replaced by arrayList which uses dynamic array and vector uses static array and it is synchronized and thread safe
         2.stack->it is a class which implements vector and it is used to store the data in LIFO(last in first out) manner and it has methods like push(),pop(),peek
         3.queue->it is a interface which is implemented by linkedlist and it is used to store the data in FIFO(first in first out) manner and it has methods like add(),remove(),element()

         HASTABLE ->REPLACED BY HASHAMAP AND IT IS SYNCHRONIZED AND THREAD SAFE


         THESE ARE LESSyly used in java coz we have better alternatives like arrayList and linkedList
         */

        Stack<Integer> plates=new Stack<>();
        plates.push(34);
        
        plates.push(46);
        plates.push(56);
        plates.push(67);
        System.out.println(plates.pop());
        System.out.println(plates.peek());

        Iterator<Integer> pl=plates.iterator();

        while (pl.hasNext()) {

            int n=pl.next();
            System.out.println(n);
            
        }
       Queue<String>movies=new LinkedList<>();
       movies.offer("DUNE 3");
       movies.offer("DOOMSDAy");
       System.out.println(movies.peek());
       System.out.println(movies.poll());
       System.out.println(movies);
    }
}
