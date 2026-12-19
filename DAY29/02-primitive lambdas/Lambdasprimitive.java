// package DAY29.01-Deep Dive Lambdas;
import java.util.function.*;
import java.util.*;

public class Lambdasprimitive {
    public static void main(String[] args){
        /*
           as we know that lambdas are objects and they are instances of functional interfaces

           lambdas for primitive data types are used to reduce the overhead of boxing and unboxing of primitive data types

              problem we faced before using lambdas for primitive data types was that we had to use wrapper classes for primitive data types which caused overhead of boxing and unboxing of primitive data types
              

           how autoboxing an unboxing works in lambdas for primitive data types
           when we use lambdas for primitive data types the compiler automatically boxes and unboxes the primitive data types to their wrapper classes and vice versa

           when we use lambdas for primitive data types we can use the following functional interfaces
           1. IntFunction->takes only one int argument and returns a value
           2. IntPredicate->takes only one int argument and returns a boolean value
           3. IntConsumer->takes only one int argument and returns nothing  
           4. IntSupplier->takes no argument and returns an int value


           in primitive lambdas ,we have taken int,long and double


            functiona,consumer,supplier,predicate,operator
           
        */

           IntFunction<Integer> f = (a) -> a*a;
              /* takes only one int argument and returns a value */
              System.out.println(f.apply(5));

              IntPredicate p=(a)->a%2==0;
              /* takes only one int argument and returns a boolean value */
              System.out.println(p.test(10));

              IntConsumer c=(a)->System.out.println(a);
              /* takes only one int argument and returns nothing */
              c.accept(5);
              IntSupplier s=()->2;
              /* takes no argument and returns an int value */
              System.out.println(s.getAsInt());

              /*in how we can see that autoboxing and unboxing works in lambdas for primitive data types
                 solves the problem of overhead of boxing and unboxing of primitive data types
                 lambdas for primitive data types are used to reduce the overhead of boxing and unboxing of primitive data types

              
              */

               //   LongFunction<Long> l1=x->sSY;
               //   System.out.println(l1.accept(5));




                 /*primitive functional  INterfaces

                 taking primitives value and giving objects
                        IntFunction<T>
                        int->R
                        longFunction<T>
                        Long->R
                  DoubleFunction<T>
                        DOuble->R

                        Taking objects and giving primitives as output

                           ToIntFuntion<T>
                           ToLongFuntion<T>
                           ToDOubleFuntion<T>
                           T->int,long,doube
                     
                 */
                IntFunction<Integer>l1=x->x*3;
                System.out.println(l1.apply(5));

               DoubleFunction<Double>l2=x->x*x;
                System.out.println(l2.apply(5.2));

                LongFunction<Long>l3=x->x*x;
                System.out.println(l3.apply(23));

                ToIntFunction<Integer> t1=x->x*3;
                System.out.println(t1.applyAsInt(5));

                 ToDoubleFunction<Double> t2=x->x*3;
                System.out.println(t2.applyAsDouble(5.23));

                 ToLongFunction<Long> t3=x->x*3;
               //  System.out.println(t3.applyAsLong(12));



               /*Primitive consume family
               Takes an input an gives nothin in return
                     IntConsume  int->vbid
                     LongConsume  long->void
                     DOubleConsume  double->void
                */

                     IntConsumer a1=(int x)->System.out.println(x);
                     a1.accept(56);


                     LongConsumer  s2=(long x)->System.out.println(x);
                     s2.accept(23223);  
                     
                     DoubleConsumer s3=(double x)->System.out.println(x);
                     s3.accept(23.3);


                     /*object and primtive together
                        objIntConsumer
                        (T,int)->void
                        objLongCOnusmer
                        (T,long)->void
                     */

                        ObjIntConsumer<String> oic=(q,i)->System.out.println(q+i);
         oic.accept("hello", 5);

         ObjLongConsumer<String> olc=(w,l)->System.out.println(w+l);
         olc.accept("wwoow",454545);
                    
                  



                     /*
                        primitive Supplier Family
                        Takes nothing and return an object
                           (void )->intger,long,double
                        IntSupplier   ()->integer
                        DoubleSupplier()->double
                        LongSupplier  ()->long
                     
                      */

                        IntSupplier k1=()->23;
                     DoubleSupplier k2=()->23l;
                     DoubleSupplier k3=()->34.34;

                     System.out.println(k1);
                     System.out.println(k2);
                     System.out.println(k3);




                        

                        /*
                          primtiive predicate family
                          takes primtive an drteurn boolean

                          int,long,double->booelan
               */

                          IntPredicate ip=x->x>10;

                        System.out.println(ip.test(23));


                        LongPredicate lp=x->x<23;
                        System.out.println(lp.test(232));

                        DoublePredicate dp=x->x>45.34;
                        System.out.println(dp.test(22323.23));


                        /*opertor Family */

                        IntUnaryOperator uo=x->x*3;

                        DoubleUnaryOperator di=x->x*2.2;

                        LongUnaryOperator lo=x->x*2;


                        System.out.println(uo.applyAsInt(5));
                     System.out.println(di.applyAsDouble(2.3));
                     System.out.println(lo.applyAsLong(23));


                     //Binary operator for primitive values'

                     IntBinaryOperator bo=(x,y)->x*y;
                     DoubleBinaryOperator dbo=(x,y)->x+y;
                     LongBinaryOperator lbo=(x,y)->x*y+2*(x+y);

                     System.out.println(bo.applyAsInt(2, 7));
                     System.out.println(dbo.applyAsDouble(23.23, 2.0));
                     System.out.println(lbo.applyAsLong(23, 2));

    }
    
}
