import java.util.Scanner;

public class Problem15 {
    public static void main(String[] args){
        Scanner scanner = new Scanner(System.in);
        int a = scanner.nextInt();
        if (a<10000){
            int b = a%1000;
            int c = a/1000;
            int e = b%100;
            int f = b/100;
            int g = e%10;
            int h = e/10;
            System.out.println("Multiplication of the numbers are: "+ (c*f*h*g));
        }else {
            System.out.println("Not DEtermined");
        }
    }
}
