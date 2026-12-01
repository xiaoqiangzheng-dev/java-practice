class ElectricalApp2{
    private String type;
    public ElectricalApp2(){
        System.out.println("父类无参构造方法被调用");
    }
}
class TV2 extends ElectricalApp2 {
    private String brand;
    public TV2() {
    }
}
public class Example05 {
    public static void main(String[] args){
        TV2 tv = new TV2();
    }
}
