// package DAY36.03-JVM memory structure;

public class jvmstructure {
    public static void main(String[] args) {
        
        // The JVM divides its runtime memory into different areas.
        // Your page 2 shows five important areas:
        // Heap
        // Method Area
        // Stack Memory
        // Program Counter (PC)
        // Native Method Stack

        // !A.Heap Memory
        // Heap memory stores objects and arrays created during program execution.

            car c=new car();
            c.price=2332032;
            c.color="red";

            /*
             Stack
            c → reference to Student object
            Heap
            car object
            price=232032
            color=red
            Notice:
            c is a reference variable.
            The actual Student object is in the heap.
            The reference points to the object.
            What goes into Heap?
            Your page 6 lists:
            Objects
            Instance variables (as part of objects)
            Arrays
            Strings
            */

            int num[]=new int[5];
            car c1=new car();
            String name ="java";

        //             These objects and arrays are allocated on the heap.
        // Properties of Heap
        // :
        // Shared across threads.
        // Dynamic in nature.
        // Managed by Garbage Collection.
        // Usually slower to allocate from than stack memory.
      
        // -Xms → initial/minimum heap size setting.
        //  -Xmx → maximum heap size setting.
        // java -Xms256m -Xmx1g Main
        //         Meaning:
        // Initial heap size: 256 MB.
        // Maximum heap size: 1 GB.
        // These are heap settings, not the total memory limit of the entire JVM process.

        //     }

        /*
                   ! B. Stack Memory
            Stack memory stores method execution information.
            Whenever a method is called, the JVM creates a Stack Frame for that method.
            A stack frame can contain:
            Local variables
            Method parameters
            Intermediate calculation data
            Reference variables
            Return-related information
           Stack as LIFO.
            Imagine a stack of plates.
            You put one plate on top.
            You put another plate above it.
            You remove the top plate first
 */
             display();
}
  static void display(){
     System.out.println("hllo");
  }

        //   Let's understand what happens.
        // Step 1: main() starts
        // A stack frame is created for main().
                    //         STACK
                    // ----------------
                    // main()
                    // x = 5
                    // ----------------
        // Step 2: display() is called
        // A new frame is placed above main().

            //         STACK
            // ----------------
            // display()
            // a = 10
            // b = 20
            // ----------------
            // main()
            // x = 5
            // ----------------
        // Step 3: display() completes
        // Its stack frame is removed.
            //         STACK
            // ----------------
            // main()
            // x = 5

//             Step 4: main() completes
// The main frame is also removed.
// This is why the stack follows LIFO.
// Important properties of Stack
// Each thread has its own JVM stack.
// Method calls create stack frames.
// Frames are removed when methods complete.
// Local variables are stored in the method's frame.
// Stack memory is generally faster to allocate than heap memory.
// ----------------
}

class car{
    int price;
    String color;
}