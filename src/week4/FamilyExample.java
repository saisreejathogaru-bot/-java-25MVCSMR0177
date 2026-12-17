package week4;
class GrandMother {
    void chubby1() {
        System.out.println("Chubbiness");

    }
}
class Mother extends GrandMother{

}
class Saisreeja extends Mother {
    void chubby() {
        System.out.println(" More Chubbiness");

    }
}
public class FamilyExample {
    public static void main(String[] args) {

        Saisreeja obj = new Saisreeja();
        GrandMother obj2=new GrandMother();
        obj.chubby();
        obj.chubby1();
    }
}