interface flyable {
    int a=100;
    void fly();
    
}
interface movable{
    void fly();
}
class bird implement flyable{
    public void fly (){
        System.out.println("Birds can fly");

    }
}
class Aeroplanes implement flyable,movable{
    public void fly(){
        System.out.println("plane can fly");
    }
}
public class Interface{
    public static void main(String[]args){
        Brid b=new Bird();
        System.out.println(b.a);
    }
}
