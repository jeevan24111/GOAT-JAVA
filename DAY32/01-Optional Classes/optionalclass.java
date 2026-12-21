// package DAY32.01-Optional Classes;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import java.util.Optional;

import javax.management.RuntimeErrorException;

public class optionalclass {
    public static void main(String[] args) {
        /*optional classes in java are used to solve the problem of null pointer excpetion */

        /*
           !1.What  problem does an optional class solves

            what is a null
        */

            // String name=getname();
            // if(name!=null){
            //     int length=name.length();
            //     System.out.println(length);

                // name!=null->checks if it is null or not
            

            /*if i get null values from the getname() it will coz an null pointer exception.
             checkng for null on each times make the code lengthy
            called as->null-hell or null-checking-problem */

            /*optional classes solves this problem 
              imagine asking a person for his address->he may have an addres or he will not
              same concept is used by optional classes
            */Optional<String> name1=Optional.of("hello");
                name1.ifPresent(System.out::println);


            //! 2. what is an optional class 
                    /*it says that it may have a value or not
                    
                    think as a small box->box contains a value  or empty*/
                    Optional<String> name2=Optional.of("ADITHYA");
                        name2.ifPresent(System.out::println);
                // Optional<String>name2=getname();

                Optional<String>age=Optional.empty();
                //making or storing null value in age


                // remember:optional is not a replacement of every null in java.it is commonly used to represent a possibly missing return  value


                //! 3.Creating  an Optional

                // A.Optional.of()
                // use it when you are sure that vallue is not empty
                
                Optional<String> history=Optional.of("ROMAN HISTORY");
                history.ifPresent(System.out::println);


                // B.Optional.ofNullable()
                //use this when you when value might be present \
                String value=null;
                Optional<String> nulllify=Optional.ofNullable(value);
                //this will create an empty optional and using this will not throw an nullpointer exception instaed it will create an empty optional


                //C.  Optional.empty();
                Optional<String> empty1=Optional.empty();
                //use this directly when you are sure that value is not there
                System.out.println(empty1);
                System.out.println(nulllify);

                //!of()->definetly have a value
                //!empty()->definetly does not have value



                //! Getting Values from Optional 
                     
                //! A.get()
                Optional<String> v1=Optional.of("AXIS ");
                System.out.println(v1.get());

                //* don't use this blinldy coz if optional does not contiainn any values it will throw exception->NoSuchElementException */

                Optional<String> v2=Optional.empty();
                //System.out.println(v2.get());  //!NoSuchElementException

                //!B.isPresent()

                //use this when if optional is empty ,first it check whether is empty or not
                    if(v2.isPresent()){
                        System.out.println(v2.get());
                        //if value is  not present it will not throw any error
                        // safe to use 
                    }

                     if(v1.isPresent()){
                        System.out.println(v1.get());
                    }

                //! C. ifPresent(null);
                        // excutes code  only if value is present 
                        v1.ifPresent(x->System.out.println(x));
                        //if the option is empty nothtin will happen


            //! 5. DEFAULT VALUES:orElse(),orElseGet(),orElseThrow()

                    // ! A.orElse()

                    Optional<String>s1=Optional.of("hello");
                    Optional<String> s2=Optional.empty();

                    String result=s1.orElse("Unknown");
                    String r1=s2.orElse("I AM HERE");

                    System.out.println(result);
                    System.out.println(r1);

                    //* if value is present then that value is return or else value is return */
                    
                    // ! B. orElseGet()

                     String r2=s1.orElseGet(()->"GO BACk");
                     System.out.println(r2);
                     String r3=s2.orElseGet(()->"i am here ,go ");
                     System.out.println(r3);
                    //* if value is present then that value is given else it uses supplier function to return a value */

                    //! C. orElseThrow()

                        // String t1=s1.orElseThrow(()-> new RuntimeException("name not found"));
                        // System.out.println(t1);
                        // String t2=s2.orElseThrow(()->new RuntimeException("error :name not found"));
                        // System.out.println(t2);

                        //*if a value is present then it will return it or else it throws an error message */


                //! 6.ifPresentOrElse()

                //* this method handles both if value is present or not  ,value exits ->executes first code,if missing ->executes second action*/
                        Optional<String> a1=Optional.of("ZINDABAAD");

                    a1.ifPresentOrElse(
                        x->System.out.println(x),
                    ()->System.out.println("No name found")
                );


                      s2.ifPresentOrElse(
                        (x)->System.out.println(x),
                    ()->System.out.println("No name found")
                );

            //! Optional Transformation:map(),flatmap(),filter()

                    //! A. map()->transform a value

                    // !also return an optional
                    Optional<String>n1=a1.map(
                        x->x.toLowerCase()
                    );
                    System.out.println(n1);

                    //!2.filter()->checks a conditon

                    Optional<Integer>age11=Optional.of(20);

                    Optional<Integer>n2=age11.filter(
                        x->x>=18
                    );

                    System.out.println(n2);

                    //!3 flatmap()->transform without nesting


                        // user u=new user();
                        // Optional<String>res=u.
                        // flathMap(u->u.getCity());


                        // it avoid the nested Optional 

            //! 8. optional with streams
                      //! stream ->processes multiple values
                      //! Optional ->represent zero or one

                      List<Optional<String>> users=Arrays.asList(
                        Optional.of("hello"),
                        Optional.empty(),
                        Optional.of("second")
                      );

                      users.stream()
                      .flatMap(x->x.stream())
                      .forEach(System.out::println);


                    //* 1.user.stream()->creates a stream of Optional objects 2.flatmap() x->x.stream()->converts each optional into  a strea
                    // an empty optional creates an empty stream ; */

                    user u1=new user("abcd1@gmail.com");
                    user u2=new user("");
                       System.out.println(u1.getEmail());
                       System.out.println(u2.getEmail());
                
            }

           
}

//!9. eg
class user{


    private  String email;

    user(String email){
        this.email=email;
    }

    Optional<String> getEmail(){
        return Optional.ofNullable(email);
         
    }
     static  Optional<String> getCity(){
                return Optional.of("Hydrabad");


            }



}

    

