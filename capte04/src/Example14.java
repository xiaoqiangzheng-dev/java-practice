class Animal2{
    public void speak(){
        System.out.println("动物发出叫声");
    }
}
class Cat2 extends Animal2{
    @Override
    public void speak(){
        System.out.println("小猫；喵喵……");
    }
}
class Dog2 extends Animal2{
    @Override
    public void speak(){
        System.out.println("小狗；汪汪……");
    }
    public void houseKeep(){
        System.out.println("狗狗会看家");
    }
}
public class Example14 {
    public static void main(String[] args){
        Animal2 animal2 = new Dog2();
        animal2.speak();
        Dog2 dog2 = (Dog2) animal2;
        dog2.houseKeep();
    }
}
