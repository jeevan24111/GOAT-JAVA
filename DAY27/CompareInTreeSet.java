import java.util.*;
public class CompareInTreeSet {
    public static void main(String[] args) {
    
        Student s1=new  Student(23, "Rahul");
        Student s2=new Student(20, "Vivek");
        Student s3=new Student(20, "Raj");

        TreeSet<Student>t1=new TreeSet<>();
        t1.add(s1);
        t1.add(s2);
        t1.add(s3);

        
        for(Student s:t1){
            System.out.println(s.age+" ,"+s.name);  
        }


        // compareTo method is used to sort the objects in treeset and treemap and to check for duplicates

        /* 

        
        when to use comparable and when to use comparator interface
        1) if we want to sort the objects in natural order then we have to use comparable interface
        2) if we want to sort the objects in custom order then we have to use comparator interface
        */


        /*
            collections 
            utility class which has many methods to perform operations on collections like sorting, searching, etc
            it has static methods so we can call them directly using class name 
            
            collections.sort(list) -> to sort the list in natural order
            collections.sort(list, comparator) -> to sort the list in custom order      
            collections.reverse(list) -> to reverse the list
            collections.shuffle(list) -> to shuffle the list
            collections.binarySearch(list, key) -> to search the key in the list
            collections.max(list) -> to get the maximum element in the list     
            collections.min(list) -> to get the minimum element in the list 
            collections.frequency(list, key) -> to get the frequency of the key in the list
            collections.disjoint(list1, list2) -> to check if two lists are disjoint or not
            collections.copy(dest, src) -> to copy the src list to dest list
            collections.fill(list, obj) -> to fill the list with the obj
            collections.replaceAll(list, oldVal, newVal) -> to replace all the oldVal with newVal in the list
            collections.rotate(list, distance) -> to rotate the list by the distance
            collections.swap(list, i, j) -> to swap the elements at index i and j in the list
            collections.disjoint(list1, list2) -> to check if two lists are disjoint or not
            collections.unmodifiableList(list) -> to get an unmodifiable view of the list
            collections.unmodifiableSet(set) -> to get an unmodifiable view of the set
            collections.unmodifiableMap(map) -> to get an unmodifiable view of the map
            collections.unmodifiableCollection(collection) -> to get an unmodifiable view of the collection
            collections.synchronizedList(list) -> to get a synchronized view of the list
            collections.emptyList() -> to get an empty list
            collections.singletonList(obj) -> to get a list with single element obj
            collections.nCopies(n, obj) -> to get a list with n copies of obj
            collections.enumeration(list) -> to get an enumeration of the list
        
        */
       
}
}


class Student implements Comparable<Student>{
    int age;
    String name;

    public Student(int age, String name) {
        this.age = age;
        this.name = name;
    }

    @Override
    public int compareTo(Student s1) {
        return this.age-s1.age;
    }
}