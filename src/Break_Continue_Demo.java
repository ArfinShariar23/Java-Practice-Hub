public class Break_Continue_Demo {
    public static void main(String[] args) {
        for(int i=1; i<=10; i++){
            if(i==3){
                System.out.println("Not Stopping Here");
                continue;
            }
            if(i==5){
                System.out.println("Stopping Here...");
                break;
            }
            System.out.println(i);
        }
    }
}
