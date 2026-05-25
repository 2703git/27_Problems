import java.util.Scanner;

public class Problem8 {
    public static void main(String[] args){
        Scanner scanner = new Scanner(System.in);
        int a = scanner.nextInt();
        if (a<10000) {
            int b = (a/1000) * ((a/10)%10);
            System.out.println("Multiplication: " + b);
        }
    }
}
