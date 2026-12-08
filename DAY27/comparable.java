import java.util.*;

public class comparable{

    public static void main(String[] args) {
        Student s1=new  Student(23, "Rahul");
        Student s2=new Student(20, "Vivek");
 Student s3=new Student(20, "Raj");

                System.out.println(s1);
                System.out.println(s2);
                System.out.println(s3);

                List<Student>l1=new ArrayList<>();
                l1.add(s1);
                l1.add(s2);
                l1.add(s3);
                Collections.sort(l1);

                for(Student s:l1){
                    System.out.println(s.age+" ,"+s.name);
                }

        /* In primitive data types java knows how to sort them 
          supppose if i have 9,2,1,4,8,6->sort=>1,2,4,6,8,9

          but how do i know sort objects in java
          that can be done using comparable interfaces 
          what it does is->we have to compare objects on the basis of age or name

          we have to override the method called compareTo of comparable interface

          compareTo methods return type is int why?
          coz-> while comparing results may be zero,pos,neg
          In boolean it has only two values->true & false but no 3rd variable 
          since we have 3 states so that we use int as a return type for CompareTo function.


          if -ve->then it is smaller,if +ve then it is larger  else they are equal

          if this.age-s1.age 
          


          then it will gives -ve if this.age<s1.age
          then it will gives +ve if this.age>s1.age
          then it will gives 0 if this.age==s1.age

          Suppose if  i store them in TreeSet then it will sort them automatically based on age or name if duplicates are there then it will not store them in TreeSet`





        */
       TreeSet<Student>t1=new TreeSet<>();
         t1.add(s1);
        t1.add(s2);
        t1.add(s3);

          Collections.sort(l1);

                for(Student s:l1){
                    System.out.println(s.age+" ,"+s.name);
                }


                //Danger of 0 return value in compareTo method
                Student s4=new Student(20, "Raj");
                Student s5=new Student(20, "Raj");
                System.out.println(s4.compareTo(s5));   
                //s4.compareTo(s5) will return 0 because both objects are equal but they are not same objects
                //so if we store them in TreeSet then it will not store them because it will consider them as duplicates because compareTo method returns 0 for both objects
                //so it will not store them in TreeSet because it will consider them as duplicates because compareTo method returns 0

                //treeset and treemap used compareto method to check for duplicates and to sort the objects

                //in case of hashset and hashmap it uses hashcode method to check for duplicates and to sort the objects



                // RULE
                
                //If a.compareTo(b) returns 0, then a.equals(b) should return true. If a.compareTo(b) returns 0, then a and b are considered equal in terms of ordering, and they should be treated as equal objects. If a.compareTo(b) returns 0 but a.equals(b) returns false, it can lead to unexpected behavior when using sorted collections like TreeSet or TreeMap.

                

    }
}


class Student implements Comparable<Student>{
    int age;
    String name;


    Student(int age,String name){
        this.age=age;
        this.name=name;
    }


    /**
      here why my return type is int because compareTo method return type is int
      why we dont use boolean because we have 3 states->less than,greater than,equal to
      it is difficult to represent 3 states in boolean so we use int as a return type for compareTo method

      Enum is also used to represent 3 states but it is not used here
      because enum is used to represent a group of constants but here we are comparing two objects so we use int as a return type for compareTo method  

      that is why we use int as a return type for compareTo method
    */
    // @Override 
    // public  int compareTo(Student o){
    //     return Integer.compare(this.age, o.age);
    // }


    public int compareTo(Student o){
        return this.name.compareTo(o.name);

        //follows lexicographical order to compare the strings
    }
    @Override
    public String toString(){
        return age+" ,"+name;
    }

    //based on age objects get sorted here
}
