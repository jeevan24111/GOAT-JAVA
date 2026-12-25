// package DAY36.02-Why is memory management important;

import java.util.ArrayList;
import java.util.List;

public class whymemorymanagement{

    public static void main(String[] args) {
        
        /*
             !A.       Memory leak
            A memory leak happens when a program unnecessarily retains references to objects that it no longer needs.

*/

            List<Student> students =new ArrayList<>();

            // while(true){
            //     students.add(new Student());
            // }

                    /*What happens?
        A new Student object is created.
        Its reference is added to the list.
        The list continues holding references.
        Objects cannot be garbage-collected while they remain reachable.
        Memory usage keeps increasing.
        Eventually, the application may run out of memory. */

        
            // !B.Performance degradation
            // If an application continuously allocates memory and performs excessive garbage collection, its performance may decrease.

            //  !C.Memory-related errors
            // Two important errors are:
            // Error Meaning Common reason
            // OutOfMemoryError JVM cannot allocate required memory Heap memory exhausted
            // StackOverflowError Thread stack exceeds its available capacity Excessive recursion\

            // !!!-Important difference:
            // Heap problem → OutOfMemoryError (commonly).
            // Stack problem → StackOverflowError.
    }
}

class Student{

}
