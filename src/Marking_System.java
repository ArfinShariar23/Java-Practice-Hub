import java.util.Scanner;

public class Marking_System {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        //Taking total Student Number
        System.out.print("Enter Total Number of Student: ");
        int student = input.nextInt();
        //Array Call
        int [] marks = new int[student];
        //Taking marks as input and store on array
        for(int i=0; i<=student; i++){
            System.out.print("Enter the Marks of Student "+i+". "+marks[i]);
            marks[i] = input.nextInt();
        }
        //Printing Student Number with their following grade
        for(int i=0; i<=student; i++){
            int mark = marks[i];
            String grade;

            //Grading Logic
            if(mark>=90){
                grade = "A+";
            }
            else if(mark>=80){
                grade = "A";
            }
            else if(mark>=70){
                grade = "B";
            }else if(mark>=60){
                grade = "C";
            }else if(mark>=50){
                grade = "D";
            }
            else if(mark>=40){
                grade = "E";
            }
            else{
                grade = "F";
            }

            System.out.println("Student "+i+". got "+marks[i]+" which mean Grade = "+grade);
        }

    }
}
