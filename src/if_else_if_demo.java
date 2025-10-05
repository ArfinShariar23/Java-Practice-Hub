public class if_else_if_demo {
    public static void main(String[] args) {
        int marks = 50;
        if(marks >= 90){
            System.out.println("A+");
        }else if(marks>=75){
            System.out.println("B");
        }else if(marks>=50){
            System.out.println("C");
        }
        else{
            System.out.println("Fail");
        }
    }
}
