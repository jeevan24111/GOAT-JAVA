// package DAY31.01-intermediate methods;

import java.util.*;
import java.util.stream.Stream;
public class intermediate {
    public static void main(String[] args) {
        
        /*
           java  streams have 3 sections
           ->start
           ->intermediate 
           ->end

           we have many intermediate methods 
           1.filter
           2.map
           3.maptoInt()
           4.mapToDouble 
           5.flatmap
           6.sorted
           7.limt
           8.skip
           9.distinct
           10.peek
        */

       List<Integer> li=new ArrayList<>(List.of(12,211,2,4,6,8));
       li.stream()
       .filter(x->x>5)
    .forEach(System.out::println);


        //filter will filter out element based on condition
        List<Integer>li2=
        li.stream()
        .filter(x->x>20)
        .map(x->x*2)
        .toList();

        System.out.println(li2);


        //map will chanes the exact value like mapping each value with required internsion

       List< List<Integer>> li3=List.of(
        List.of(1,2,3),
        List.of(6,7,8)
       );

       li3.stream()
        .flatMap(x->x.stream())
        .forEach(System.out::println);

        //here in flat map we have nested List each list is diff like a 2d array
        //so in each list are treated as stream 

        li3.stream()
        .flatMap(x->x.stream())
            .filter(x->x>2)
            .map(x->x*2)
            .peek(System.out::println)
            .sorted()
            .distinct()
            .forEach(System.out::println);

            //sorted is use for sorting elements
            //distinct will allow only unqiue unique elements in it
            //peek is used to check before and after like peeking and seeing its status at that insatnt

            
                Stream.iterate(1,x->x+1)  //starting number,lambdas->how to increment value
                    .limit(100)  //limit upto where it has to go
                    .skip(12)  //skiiping this value 
                    .forEach(System.out::println);


            // MaptoInt and maptoDOuble are best methods for replace of interger and double LIst coz they have autoboxing and unboxing 
            // so ther these methods helps

           int arr[]=new int[5];
           for (int i : arr) {
                arr[i]=i*2;
           }

        
//             No.	Method	Main Purpose
// 1	filter()	Select elements using a condition
// 2	map()	Transform elements
// 3	mapToInt()	Convert to IntStream
// 4	mapToDouble()	Convert to DoubleStream
// 5	flatMap()	Flatten nested streams
// 6	sorted()	Sort elements
// 7	limit()	Take first N elements
// 8	skip()	Skip first N elements
// 9	distinct()	Remove duplicates
// 10	peek()	Inspect elements for debugging
        }
    }
