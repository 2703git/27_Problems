import java.util.Scanner;

public class Problem4 {
    public static void main(String[] args){
        Scanner scanner = new Scanner(System.in);
        int c = scanner.nextInt();
        System.out.println("Volume: " + c*c*c );
        System.out.println("Surface Area: "+ 6*c*c);
    }
}
