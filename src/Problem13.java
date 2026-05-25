import java.util.Scanner;

public class Problem13 {
    public static void main(String[] args){
        Scanner scanner = new Scanner(System.in);
        int a = scanner.nextInt();
        if (a<1000){
            int b = a%100;
            int c = a/100;
            System.out.print(b);
            System.out.print(c);
        }else
            System.out.println("Not determined");
    }
}
