import java.util.Scanner;

public class Problem_7PD {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        System.out.print("Enter Columns Number: ");
        int row = input.nextInt();
        for(int i=1; i<=row; i++){
            for(int j=1; j<=i; j++){
                System.out.print(j+" ");
            }
            System.out.println();
        }
    }
}
