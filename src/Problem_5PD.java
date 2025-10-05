import java.util.Scanner;

public class Problem_5PD {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        System.out.print("Enter Row Number: ");
        int row = input.nextInt();
        System.out.print("Enter Column Number: ");
        int col = input.nextInt();

        for(int i=1; i<=row; i++){
            for (int j=i; j<=col; j++){
                System.out.print("* ");
            }
            System.out.println();
        }
    }
}
