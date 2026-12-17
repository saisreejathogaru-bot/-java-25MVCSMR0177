package week2;
class chatBandar{
    chatBandar(){
        System.out.println("Construtor is called");
    }
    int puri;
    int katlet;
    void katletMaking(){
        System.out.println(puri);
    }
    void puriMaking(){
        System.out.println(katlet);
    }
}
public class panipuriexample {
    public static void main(String[]args){
        chatBandar obj=new chatBandar();
        obj.puri=10;
        obj.katlet=20;
        obj.katletMaking();
        obj.puriMaking();
    }
}