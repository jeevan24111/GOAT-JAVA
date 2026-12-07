// package DAY28.02-Lambdas;
import java.util.*;

public class lambdas {
    public static void main(String[] args) {


/*functional interface have only 1 abstract method
and static methods and default methods


function interfaces are used to implement lambda expressions in java 
do not focus on objects also focus on methods because functional interfaces are used to implement methods in java
*/

/* lambdas expression general form is 
    (parameters) -> {body of the method}
    eg->
*/

        List<Student>l1=new ArrayList<>();
        l1.add(new Student(19, "Ajay", 78));
        l1.add(new Student(12, "Vivek", 25));
        l1.add(new Student(22, "John", 89));
        l1.add(new Student(18, "Kishor", 67));

        // Collections.sort(l1,objects of diff sort)

        // for(Student s:l1){
        //     System.out.println(s.age+" ,"+s.name+" ,"+s.marks);
        // }

        Collections.sort(l1,(s1,s2)->{

            //java knows that u are talking about the Student class only 
            return s1.age-s2.age;
        });

        for(Student s:l1){
            System.out.println(s.age+" ,"+s.name+" ,"+s.marks);
        }

        Collections.sort(l1,(s1,s2)->{
             return s1.compareTo(s2);
        });

           for(Student s:l1){
            System.out.println(s.age+" ,"+s.name+" ,"+s.marks);
        }

       TreeSet<Student>m1=new TreeSet<>();
        m1.add(new Student(12,"Ajay",34));
         m1.add(new Student(12,"Vivek",35));
          m1.add(new Student(12,"Rahul",64));

        //   Collections.sort(m1,(a1,a2)->{
        //         return a1.compareTo(a2);
        //   });


    }
    
}

class Student implements Comparable<Student>{
    int age;
    String name;
    int marks;

    Student(int age,String name,int marks){
        this.age=age;
        this.name=name;
        this.marks=marks;
    }

    @Override 
    public int compareTo(Student o){
        return this.age-o.age;
    }

    //this becomes tightly coupled based on age we are sorting but i need to sort in diff criteria .
}


//diff lambda expressions for diff criteria of sorting

/*
1.mutiple parameters
(a,b)->a+b

2.single parameter
x->x*x;
3.no parameter
()->sout("hellp");


4.multli line 
    (a,b)->{
      int sum=a+b;
      return sum;
    }

*/

/*
   (s1,s2)->s1.age=s2.age;


   how do java know this that s1 and s2 are of type Student class
   because we are passing the list of Student class objects in the sort method and sort method is
   accepting the comparator interface object and comparator interface has a compare method which accepts 2 objects of the same type and we are passing the list of Student class objects in the sort method so java knows   that s1 and s2 are of type Student class

   from the current context java knows that s1 and s2 are of type Student class because we are passing the list of Student class objects in the sort method and sort method is accepting the comparator interface object and comparator interface has a compare method which accepts 2 objects of the same type and we are passing the list of Student class objects in the sort method so java knows that s1 and s2 are of type Student class

   target typing 


   lambdas uses functional interface ->only one abstract method and other methods have more than one abstract methods 
   then java does not know whose abstract method is of Student class 
   thats why we use functional interface

   in function interface there can be only one abstract method if we try to write other gives compile time error 
*/
