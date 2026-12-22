import java.util.ArrayList;
import java.util.Arrays;
import java.util.Iterator;
import java.util.List;
import java.util.Spliterator;

public class parallel{
    public static void main(String [] args){
        /* we have learnt stream () which are sequential in nature
            now we are going to learn parallel 
            what problem they have solved and what are advantages of using parallel streams
        */

            //! 1.Firt understand Normal stream()

            // List<Integer> num=Arrays.asList(1,2,3,4,5,6,7);

            // num.stream()
            //     .filter(x->x>3)
            //     .map(x->x*2)
            //     .forEach(System.out::println);

            //!here in normal stream->it is a normaL Sequential operation in which each time a single elements are processed

            //* map and filter are stateless methods->means they can operate on single element */

            /*java takes the first element 1 and that is passed through stream and then filter condition is checked,after that it is passed to map and gets multiplied by 2
             AND VALUES ARE PRITINED
            */

             //!SEQUENTIAL stream ->one processiing thread

             //! 2. What is parallel streams

                // Imagine you have 10 lakhs student and you want the filter the student and map and get each student,by sequential stream it will be a heavy procedure ,here comes parallel stream.Which is a multi thread process 

                //which means it will->breaks the data into chunks and multiple threads process each chunks and processing of each thread time will be diff

                //! i.e called a parallel streams

                List<Integer> student=Arrays.asList(12,34,56,67,78);

                student.parallelStream()
                        .filter(x->x>5)
                        .forEachOrdered(System.out::println);// maintain order
                        // .forEach(System.out::println); will not maintain order

                    /*
                    here multi threads are created and each chunk is handled by each thread               
                    */

                    // 1.split
                    // 2.assign
                    // 3.process
                    // 4.combine

                    // forkJoinPool is used by java for parallel stream


                    // ! 3, how to create an parallel stream

                       List<Integer> student1=Arrays.asList(12,34,56,67,78);

                student1.parallelStream()
                        .map(x->x*2)
                        .forEachOrdered(System.out::println);




                        //preserving order can reduce some parallel execution

                    
                //! 4.REal life eg :processing employee salaries

                List<Double> salarieList=Arrays.asList(23000.23,34555.23,55677.23,50004.23);
                

                 salarieList.parallelStream()
                    .filter(x->x>40000.00)
                    .forEachOrdered(System.out::println);

                   double total= salarieList.parallelStream()
                        .mapToDouble(x->x)
                        .sum();

                        System.out.println(total);

                    

                // !5.What is a split iterator

                //* split iterator->spilt+iterator */

                //iterator->which   is used iterate over collection 
                
                List<Integer> m1=new ArrayList<>(List.of(10,20,30,50));

                Iterator<Integer> a1=m1.iterator();

                while (a1.hasNext()) {
                     int m2=a1.next();
                     System.out.println(m2);
                    
                }

                // but this is used for sequential processing but in parallel stream java divided into threads and chunks

                //here split iterator helps to iterate over paralle streams


                // !Methods of parallel streams

                //!1.tryadvance

                List<Integer> v1=new ArrayList<>(List.of(12,34,45,45,7));

                Spliterator<Integer> sp=v1.spliterator();
                sp.tryAdvance(System.out::println);


                //try advance reads a single elements  and advance itis position //12

                // !B. forEachReamining

                //  processes all  remaining elements 

                sp.forEachRemaining(System.out::println);

                //! 3. trysplit()

                // this will try to divide the remaining elements into two parts

                List<String> nm=new ArrayList<>(List.of("rahul","amith","priya"));

                Spliterator<String> w1=nm.spliterator();

                Spliterator<String> w2=w1.trySplit();

                w1.forEachRemaining(System.out::println);
                System.out.println("2nd part");
                w2.forEachRemaining(System.out::println);

                // ! d.estimate size()

                // estimates the number of remainig elements

                System.out.println(w1.estimateSize());
                System.out.println(w2.estimateSize());

                // ! E.charactersistic()

                // describes property of data source 
                // eg,it can tell java whether elements are ordered distinct sorted or have a known size 

                // 7.how spliitors helps parallel streams


    }
}