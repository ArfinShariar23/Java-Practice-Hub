import java.util.Scanner;

public class Array2_demo {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        System.out.println("Enter Total Number of Student: ");
        int student = input.nextInt();

        int[] marks = new int[student];
        //Taking input Marks
        for(int i=0; i<student; i++){
            System.out.print("Enter Marks for Student "+(i+1)+": ");
            marks[i] = input.nextInt();
        }
        System.out.println();
        //Output Marks
        for(int i=0; i<student; i++){
            System.out.println("Marks of Student "+(i+1)+". is = "+marks[i]);
        }
    }
}
