import java.util.*;
import java.util.stream.Collector;
import java.util.stream.Collectors;
public class ternarymethods{
    public static void main(String[] args) {
        /*
        
           in java stream there are many ternary methods
           they are

           A.Collecting result
              1.toList()->Converts stream elements into an unmodifiable List.
             2.collect()->Collects elements into a List, Set, Map, etc.

        B.Reducing
            -reduce()->Combines all elements into one value.
            -sum(),max(),min(),average(),count()
            sum()	Calculates the total sum.	mapToInt(n -> n).sum()
            max()	Finds the maximum value.	max()
            min()	Finds the minimum value.	min()
            average()	Calculates the average.	average()
            count()	Counts the number of elements.	count()

        c.Searching/matching
          ->findfirst()
          ->nonematch()
          ->anymatch()
          ->allmatch()

                        Method	Description	Return Type
            findFirst()	Returns the first element.	Optional<T>
            findAny()	Returns any one element.	Optional<T>
            anyMatch()	Checks whether at least one element matches.	boolean
            allMatch()	Checks whether all elements match.	boolean
            noneMatch()	Checks whether no elements match.	boolean 


                                Easy way to remember:
                    - findFirst() → Find the first element.
                    - findAny() → Find any element.
                    - anyMatch() → At least one should match.
                    - allMatch() → Every element should match.
                    - noneMatch() → No element should match.

        d.iterations
           ->forEach
           ->forEachOrded()

                                Method	Description
                    forEach()	Performs an action on each element.
                    forEachOrdered()	Performs an action on each element while maintaining encounter order.


                                    Difference:
                - forEach() → Does not guarantee encounter order for parallel streams.
                - forEachOrdered() → Maintains encounter order, even with parallel streams.
        */


        //Iteraions
    List<Integer> list=new ArrayList<>(List.of(11,23,1,2,5,2,3,90));

        list.stream()
        .filter(x->x>5)
        .map(x->x*2)
        .forEach(System.out::println);
        // .forEachOrdered(System.out::println);


       List<Integer>li1= list.stream()
        .filter(x->x>2)
        .collect(Collectors.toList());
        System.out.println(li1);


        // used to collect data in a List

        Set<Integer>s1= list.stream()
        .filter(x->x>2)
        .collect(Collectors.toSet());
        System.out.println(s1);

        // used to collect data in a SET


        // REDUCE

        int sum=list.stream()
        .reduce(0,(a,b)->a+b);
        //used to reduce all value to one 
        System.out.println(sum );

    long count=list.stream()
    .filter(x->x>2)
    .count();

    System.out.println(count);
    //return long which is a count of number

    Optional<Integer> num=list.stream()
    .filter(x->x>10)
    .findFirst();
    System.out.println(num);


    boolean num1=list.stream()
    .filter(x->x>10)
    .anyMatch(x->x%2==0);

    System.out.println(num1);


    int s3=list.stream()
    .filter(x->x>2)
    .mapToInt(x->x)
    .sum();
    System.out.println(s3);

    OptionalDouble n1=list.stream()
    .filter(x->x>1)
    .mapToDouble(x->x)
    .average();
    System.out.println(n1);

    OptionalDouble n2=list.stream()
    .filter(x->x>1)
    .mapToDouble(x->x)
    .max();
    System.out.println(n2);

        OptionalDouble n3=list.stream()
    .filter(x->x>1)
    .mapToDouble(x->x)
    .min();
    System.out.println(n3);
    


    }
/* 
            Category  -	Methods ---	Purpose

            Collecting	toList(), collect()	Store results
            Reducing	reduce()	Combine elements
            Aggregating	sum(), max(), min(), average(), count()	Calculate results
            Searching	findFirst(), findAny()	Find elements
            Matching	anyMatch(), allMatch(), noneMatch()	Check conditions
            Iteration	forEach(), forEachOrdered()	Process elements
    */
            }