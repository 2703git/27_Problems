import java.util.Scanner;

public class Problem9 {
    public static void main(String[] args){
        Scanner scanner = new Scanner(System.in);
        int a = scanner.nextInt();
        if (a<10000){
            System.out.println("Tens Place : " + ((a/10)%10));
        }else {
            System.out.println("Not Determined");
        }
    }
}
