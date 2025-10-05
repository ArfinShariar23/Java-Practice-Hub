import java.util.Scanner;

public class Problem_9PD {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        System.out.print("Enter Start Value: ");
        int num = input.nextInt();
        for(int i=1; i<=num; i++){
            for(int j=1; j<=num-i+1; j++){
                System.out.print(j+" ");
            }
            System.out.println();
        }
    }
}
