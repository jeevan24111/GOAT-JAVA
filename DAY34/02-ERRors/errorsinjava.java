// package DAY34.02-ERRors;

public class errorsinjava {
    public static void main(String[] args) {
        
        //! ERRORS

        //! 1.outofMemory
        //* when JVM cannot allocate the required memory */

        //!2.StackOverflow
        Can occur when recursive method calls consume too much stack memory.
// Example:
        // test();
    }

    public static void test(){
        test();
    }
    
}
