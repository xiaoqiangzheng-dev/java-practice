class Animal1{
    public void speak(){
        System.out.println("动物发出叫声");
    }
}
class Cat1 extends Animal1{
    @Override
    public void speak(){
        System.out.println("小猫；喵喵……");
    }
}
class Dog1 extends Animal1{
    @Override
    public void speak(){
        System.out.println("小狗；汪汪……");
    }
}
public class Example13 {
    public static void main(String[] args){
        Animal1 animal1 = new Cat1();
        Animal1 animal2 = new Dog1();
        animal1.speak();
        animal2.speak();
    }
}
