// package DAY36.05-How java program executes inside JVM;

public class howjavaexecutes {
    public static void main(String[] args) {

        int x = 5;

        Student s1 = new Student("Aditya", 20);

        s1.name = "Rahul";

        /*
                Step 1: JVM starts
        When you run the Java program, the JVM starts.
        Step 2: Class loading
        The Class Loader loads the required class files.
        For example:

        Demo.class
Student.class

                    The class-loading process involves three main stages:
        Loading – finds and loads the class bytecode.
        Linking – verifies, prepares and resolves class information.
        Initialization – executes static initializers and static field initializers.
        Your notes show loading the .class file, reading bytecode and creating class-related entries in the Method Area.
        Step 3: Main thread is created
        The JVM starts the main thread to execute:

        public static void main(String[] args)

        The main thread has its own stack and PC register.
        Step 4: main() stack frame is created

        int x = 5;

        The JVM creates a stack frame for main().
        The local variable x is stored in the main method's local variables.
        Step 5: Student object is created

        Student s1 = new Student("Aditya", 20);
        Two important things happen:
        A Student object is created in the heap.
        Reference variable s1 is stored in the main method's local variables

                A Student object is created in the heap.
        Reference variable s1 is stored in the main method's local variables.
      
        Step 6: Constructor executes
            The Student constructor is called.
            Student(String name, int age) {
        this.name = name;
        this.age = age;
    }
        A constructor invocation uses a stack frame.
        The object fields receive their values.
        Step 7: Reference is used

        s1.name = "Rahul";
        
        The JVM follows the reference s1 and updates the object's name field.
        The object remains in the heap.

        */
        
    }
}



class Student {

    String name;
    int age;

    Student(String name, int age) {
        this.name = name;
        this.age = age;
    }
}

