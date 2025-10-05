import java.util.Scanner;

public class Problem_4PD {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        System.out.print("Please Enter Number: ");
        int num = input.nextInt();

        for(int i=1;i<=num; i++){
            for(int j=1; j<=num;j++){
                System.out.print("* ");
            }
            System.out.println();
        }
    }
}
