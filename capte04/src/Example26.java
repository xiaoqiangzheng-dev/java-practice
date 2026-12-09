class AgeIllegalException extends Exception{
    public AgeIllegalException(String message){
        super(message);
    }
}
public class Example26 {
    public static void saveAge(int age) throws AgeIllegalException{
        if (age > 0 && age < 150){
            System.out.println("年龄被保存成功：" + age);
        }else{
            throw new AgeIllegalException("您输入的年龄不合法！");
        }
    }
    public static void main(String[] args) {
        try {
            saveAge(225);
        }catch (AgeIllegalException e){
            System.out.println(e.getMessage());
        }
    }
}
