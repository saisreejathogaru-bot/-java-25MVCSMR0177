package week5;

class sreejaDad{
    void laddu(){
        System.out.println("sreejaDad Won");
    }
}

class sreeja extends sreejaDad{
    void laddu() {
        System.out.println("sreeja Won");
    }
    void jumka(){
        System.out.println("lakme jumka");
    }
}

public class RuntimePolymorphism {
    public static void main(String[] args) {

//    sreejaDad obj1=new sreejaDad();
//    sreeja obj2=new sreeja();

      sreejaDad obj=new sreeja();
      sreeja obj2=new sreeja();
      obj2.jumka();
    }
}
/*  sreejaDad obj = new sreeja();
    reference         actual obj
 */