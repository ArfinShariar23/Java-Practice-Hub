public class Array_Demo {
    public static void main(String[] args) {
        int [] array = new int[5];
        array[0] = 00;
        array[1] = 10;
        array[2] = 20;
        array[3] = 30;
        array[4] = 40;

        System.out.println(array[1]);
        System.out.println(array[2]);

        System.out.println("Length of Array = "+array.length);

        //Access Array Element through Loop
        for(int i=0; i<array.length; i++){
            System.out.print("["+i+"]"+array[i]);
        }
    }
}
