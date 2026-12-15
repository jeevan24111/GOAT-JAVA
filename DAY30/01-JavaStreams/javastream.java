// package DAY30.01-JavaStreams;

import java.util.*;

public class javastream {
    
    public static void main(String[] args) {
        
        /*Streams in java
            stream->represent flow of water
            which have starting,intermediate and end part
            all these are compulsary part of stream
            if any one of these is missed then it will error


            how streams came in java

            suppose u have list of employees
            in that employee list if you need employees list whose salary is greater >50000 and get there names

            and make a these into a single list 

            by manual code it is very difficult or complex 
            we can do it in a simple way by using java streams
            what it does it simple steps we have do operations like sql and all
        */

            List<Integer> list=new ArrayList<>();
            list.addAll(List.of(1,2,3,4,5,6));

            list.stream()
                .map(x->x>3)
                .forEach(System.out::println);

/* 
         List<String> employee=new ArrayList<>();
         for(String s:employee){
            if(s.employee>5000){
                map(s.names);
            }
         }

         long procedure 
            */


         /*
            streams->
                    
         */
    }
}
