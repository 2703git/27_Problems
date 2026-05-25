import java.util.Scanner;

public class Problem20 {
    public static void main(String[] args){
        Scanner scanner = new Scanner(System.in);
        int a = scanner.nextInt();
        int b = (a/10)+(a%10)*100;
        System.out.println(b);
    }
}
