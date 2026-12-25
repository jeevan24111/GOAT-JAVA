// package DAY36.01- What is Memory Management;

public class memorymanagement {
    public static void main(String[] args) {
        int x=4;
        int c=20;
        // !        What is memory management?
        // Memory management means allocating, using, updating and freeing memory while a program executes.
        // Whenever we run a Java program, it needs memory to store things such as:
        // Variables
        // Objects
        // Class information
        // Method execution information
        // Temporary data

            //         three main memory operations  
            // Memory allocation
            // Memory use or update
            // Memory deallocation or freeing

            int a=10;
            int b=0; // MEnmory allocation

            Student s1=new Student(); //object

        //           x  stores an integer value.
        // new Student() creates a Student object.
        // s1 stores a reference to that object.
        //     }

        /*
                    Manual vs automatic memory management
            Manual memory management
            Languages such as C/C++ allow programmers to manage memory manually using operations such as malloc() and free().
            Automatic memory management
            Java uses Garbage Collection (GC) to automatically reclaim memory from eligible unused objects.
            Remember: Java developers generally do not manually free objects. The JVM's Garbage Collector manages heap memory.
                    
        */
}
}
class Student{

}