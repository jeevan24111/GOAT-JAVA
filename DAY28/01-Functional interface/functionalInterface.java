// package DAY28.01-Functional interface;
import java.util.*;
public class functionalInterface {
    public static void main(String[] args) {
        //Why we need FUnctional INterfaces in java

        /*
          what are functional interfaces in java
          ->as we know how compare 2 objects by using comparable interface which is used for natural ordering for sorting

          as we know that java is oops based language,if we treat everything is in objects it may become verbose and complex,so to avoid this java introduced functional interfaces which is used to implement lambda expressions

          behaviour of functional interfaces is defined by single abstract method which is used to implement lambda expressions

          functional interfaces are used to implement lambda expressions in java


          as we can pass arguments to a function can we pass functions to it??
          for eg->in a function we can pass arguments and also objects reference ,
          we can pass primitiye and non primitive values to a function as a arguments 
          can we pass function to a function as argument?? it is only possible ny function interfaces

        directly i cannot do it i have do it indirectly
        assume->u want pasta and u cannot go directly to chef for asking pasta
        u go to waiter and u give order to  him and then waiter goes to chef and he makes pasta

        like that this also works

        but why we need to pass behaviour to a function as argument??
        for eg->we have a function which is used to sort a list of objects and we want to sort the list of objects based on different criteria like age,name,roll number etc    
        they are different behaviour and we want to pass them to the function as argument so that we can sort the list of objects based on different criteria

        methods are written in a class and we can call them by creating object of that class but if we want to pass behaviour to a function as argument then we cannot do it directly because methods are not first class citizens in java so we need to use functional interfaces to achieve this

        behaviour and characteristics are written separately in a class and we can pass them to a function as argument by using functional interfaces

        as teacher ,student and admin need different sorting behaviour for their list of objects so we can pass different sorting behaviour to the function as argument by using functional interfaces


        comparator->compare uses generics and it is used to compare 2 objects based on different criteria like age,name,roll number etc

        comparable->compareTo uses generics and it is used to compare 2 objects based on natural ordering like age,name,roll number etc
        */

        List<Student>l1=new ArrayList<>();
        l1.add(new Student(19, "Ajay", 78));
        l1.add(new Student(12, "Vivek", 25));
        l1.add(new Student(22, "John", 89));
        l1.add(new Student(18, "Kishor", 67));

        // Collection.sort(l1);// it does not know how to compare based on what??

        Collections.sort(l1);

        // Collections.sort(l1,objects of diff sort)

        // for(Student s:l1){
        //     System.out.println(s.age+" ,"+s.name+" ,"+s.marks);
        // }


        SortbyAge age=new SortbyAge();
        SortbyName name=new SortbyName();
        SortbyMarks marks=new SortbyMarks();
System.out.println("sort by age");
        Collections.sort(l1,age);
        for(Student s:l1){
            System.out.println(s.age+" ,"+s.name+" ,"+s.marks);
        }
        System.out.println("-------------------");
System.out.println("sort by name");
        Collections.sort(l1,name);
        for(Student s:l1){
            System.out.println(s.age+" ,"+s.name+" ,"+s.marks);
        }
         System.out.println("-------------------");
         System.out.println("sort by marks");
        Collections.sort(l1,marks);
        for(Student s:l1){
            System.out.println(s.age+" ,"+s.name+" ,"+s.marks);
        }
         System.out.println("-------------------");


         /* these are verbose method to do sorting in diff order
            but we can do it in a simple way by using functional interfaces and lambda expressions
           
         */


            /* we can also do it by anonymous inner classes but it is also verbose and complex so we can do it by using functional interfaces and lambda expressions
            */

            //Anonymous inner classes are used to implement functional interfaces and they are used to implement lambda expressions
        Collections.sort(l1,new Comparator<Student>() {
            @Override
            public int compare(Student s1, Student s2) {
                return s1.marks - s2.marks;
            }
        });

        Collections.sort(l1,new Comparator<Student>() {
            @Override 
            public int compare(Student s1, Student s2) {
                return s1.name.compareTo(s2.name);
            }
            
        });

          Collections.sort(l1,new Comparator<Student>() {
            @Override 
            public int compare(Student s1, Student s2) {
                return s1.age - s2.age;
            }
            
        });
    }
    
}
//comparator accepts 2 objects and has a compare method in which we pass those 2 arguments
class SortbyAge implements Comparator<Student>{

    @Override 
    public  int compare(Student s1,Student s2){
        return s1.age-s2.age;
    }
}
class SortbyName implements Comparator<Student>{

    @Override 
    public  int compare(Student s1,Student s2){
        return s1.name.compareTo(s2.name);
    }
}
class SortbyMarks  implements Comparator<Student>{

    @Override 
    public  int compare(Student s1,Student s2){
        return s1.marks-s2.marks;
    }
}

/* now i cANNOT pass these function directly i have make objects of these class and pass those objects in sorting 
accn to what method objects i have sent ,it  sort the list

*/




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