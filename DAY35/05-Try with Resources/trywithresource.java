// package DAY35.05-Try with Resources;
import java.io.BufferedReader;
import java.io.FileReader;
public class trywithresource {
    public static void main(String[] args) {
        //!try with resources
        // First, understand the problem
        // Imagine you open a file in Java.

        // FileReader fr=new FileReader("../01-Netsed try  catch/nestedtrycatch.java");

        // Imagine you open a file in Java.
        // After using the file, you should close it.
            //         Why?

            // Because files, database connections and network connections use system resources.

            // If you forget to close them, resources can remain occupied.
        FileReader fr1;
            try{
                 fr1=null;
            }catch(Exception e){
                System.out.println(e.getMessage());
            }finally{
                // try{
                //     if(fr1!=null){
                //         fr1.close();
                //     }
                      

                // }catch(Exception e){
                //     System.out.println(e.getMessage());
                // }   
            }


            /*
              Here we manually close the file using finally.

                The problem is that this requires extra code.
                Try-with-resources approach
                Java provides a simpler solution called try-with-resources.

                It automatically closes resources after the try block finishes
            */

                try{
                    FileReader r1=new FileReader("abc.txt");
                }catch(Exception e){
                    System.out.println(e.getMessage());
                }

                /*
                  The resource is declared inside the parentheses.

                Java automatically closes it after the try block completes, whether the block finishes normally or an exception occurs.
                How does it work?
                1. Java opens the file.
                2. The try block executes.
                3. The try block finishes or an exception occurs.
                4. Java automatically closes the file.
                5. If an exception needs handling, the matching catch block executes.
     
     
                        Resource	Purpose
                File	Reading or writing files
                Database connection	Communicating with a database
                Network socket	Network communication  


                
                */


                try{
                    FileReader k1=new FileReader("abc1.txt");
                    BufferedReader k2=new BufferedReader(k1);
                }catch(Exception e){
                    System.out.println(e.getMessage());
                }

                /*
                  Traditional try-catch-finally vs try-with-resources
                Traditional approach	Try-with-resources
                Manually close resources	Automatically closes resources
                Usually requires finally	No manual finally required for closing
                More code	Less code
                Easy to forget closing	Reduces resource-leak risk
                */

     }
    
}
