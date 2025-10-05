public class Logical_Demo {
    public static void main(String[] args) {
        int age = 24;
        boolean hasID = true;

        System.out.println(age>=18 && hasID); //true
        System.out.println(age<18 || hasID); //true
        System.out.println(!(age<18)); //true
    }
}
