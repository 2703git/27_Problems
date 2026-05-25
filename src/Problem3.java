import java.util.Scanner;

public class Problem3 {
    public static void main(String[] args){
        Scanner scanner = new Scanner(System.in);
        int a = scanner.nextInt();
        int b = scanner.nextInt();
        System.out.println("Area: "+ a*b);
        System.out.println("Perimeter: "+ 2*(a+b));
    }
}
