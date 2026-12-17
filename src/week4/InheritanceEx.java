package week4;
class Parameshwar{
    int height(){
        return 510;
    }
}
class  Sreeja extends Parameshwar{
    int height(){
        return 6;
    }
}
public class InheritanceEx {
    public static void main(String[] args) {
        Sreeja obj=new Sreeja();
        System.out.println(obj.height());

    }
}

/*
Inheritance
acquiring properties & methods from 1 class to another class
total 5

single
multi level
hierarchial

java doesn't support multiple & hybrid
 */
