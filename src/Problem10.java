import java.util.Scanner;

public class Problem10 {
    public static  void main(String[] args){
        Scanner scanner = new Scanner(System.in);
        int a = scanner.nextInt();

        System.out.println("Power found by formula: " + Math.pow(a,7));

        int b=a*a;
        int c=b;
        int d=b;
        System.out.println("Power: " + a*b*c*d);
    }
}
