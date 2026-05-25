import java.util.Scanner;

public class Problem12 {
    public static void main(String[] args){
        Scanner scanner = new Scanner(System.in);
        int a = scanner.nextInt();
        if(a<1000){
            System.out.println("Hundreds place: " + a/100);
        }
        else{
            System.out.println("Not Determined");
        }
    }
}
