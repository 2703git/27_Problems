import java.util.Scanner;

public class Problem27 {
    public static void main(String[] args){
        Scanner scanner = new Scanner(System.in);
        int a = scanner.nextInt();
        if(a<1000){
            int b = (a/10)%10;
            System.out.println((a/100)*b*(a%10));
        }
    }
}
