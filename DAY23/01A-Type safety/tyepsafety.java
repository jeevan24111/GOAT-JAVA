// package DAY33.01-Type safety;

public class tyepsafety {
   public static void main(String[] args) {
    /*type safety in java means 
       a type=rule
       integer variable can store only integer values in them not other values
       same for different data types
       and 

       it is necessary to follow
    */

       int age=10;
    //    int age12="helllo";gives error

    System.out.println(age);

    String name="hii";
    // String age2=30;
    System.out.println(name);

    //in class
    dog d=new dog();
    animal a=d;
    //every dog is an animal
    a.sound();
    //call dogs sound 
    // 
    
      animal a1=new cat();
      dog  c=(dog)a;
      // not every animal is dog
      c.sound();
    
}
}

class animal{
   void sound(){
      System.out.println("animal is sounding");
   }
}

class dog extends  animal{
   @Override
   void sound(){
      System.out.println("bark--");
   }

}

class cat extends  animal{

   @Override
   void sound(){
      System.out.println("meow---");
   }
}

