import java.util.Scanner;
public class Problem_1CS {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        System.out.println("Enter First Number: ");
        int number1 = input.nextInt();
        System.out.println("Enter Second Number: ");
        int number2 = input.nextInt();
        System.out.println("Enter Third Number: ");
        int number3 = input.nextInt();

        if(number1>number2 && number1>number3){
            System.out.println("Number 1 is greater then others");
        }else if(number2>number1 && number2>number3){
            System.out.println("Number 2 is greater then others");
        }else if(number3>number2 && number3>number1){
            System.out.println("Number 3 is greater then others");
        }else{
            System.out.println("Invalid Input");
        }
    }
}
