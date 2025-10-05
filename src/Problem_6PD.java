import java.util.Scanner;

public class Problem_6PD {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        System.out.print("Enter the number of Rows: ");
        int rows = input.nextInt();

        //Outer loop for rows
        for(int i=1; i<=rows; i++){
            //inner loop for star
            for(int j=1; j<=i; j++){
                System.out.print("* ");
            }
            System.out.println();
        }
    }
}
