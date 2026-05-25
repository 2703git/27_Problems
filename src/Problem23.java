import java.util.Scanner;

public class Problem23 {
    public static void main(String[] args){
        Scanner scanner = new Scanner(System.in);
        int a = scanner.nextInt();
        int b = scanner.nextInt();
        int c = ((a*7)+b)*24;
        System.out.println("Hours: " + c);
    }
}
