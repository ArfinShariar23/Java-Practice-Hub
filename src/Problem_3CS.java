import java.util.Scanner;

public class Problem_3CS {
    public static void main(String[] args) {
        //Simple Calculator using Switch Case
        Scanner input = new Scanner(System.in);
        System.out.print("Enter First Number: ");
        int number1 = input.nextInt();
        System.out.print("Enter Second Number: ");
        int number2 = input.nextInt();
        System.out.print("Enter Operator: ");
        String operator = input.next();

        switch (operator){
            case "+":
                System.out.println("Result: "+(number1+number2));
                break;

            case "-":
                System.out.println("Result: "+(number1-number2));
                break;

            case "x":
                System.out.println("Result: "+(number1*number2));
                break;

            case "/":
                System.out.println("Result: "+(number1/number2));
                break;
        }
    }
}
