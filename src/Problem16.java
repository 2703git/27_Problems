import java.util.Scanner;

public class Problem16 {
    public static void main(String[] args){
        Scanner scanner = new Scanner(System.in);
        int a = scanner.nextInt();
        if (a<1000){
            int b= a%10;
            int c= (a/10)%10;
            int d= a/100;
            System.out.println(d+c+b);
        }else {
            System.out.println("Not Determined");
        }
    }
}
