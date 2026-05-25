import java.util.Scanner;

public class Problem14 {
    public static void main(String[] args){
        Scanner scanner = new Scanner(System.in);
        int a = scanner.nextInt();
        if (a<1000){
            int b = a/10;
            int c = a%10;
            int d = b%10;
            int f = a/100;
            System.out.println("Reverse order: " + c+""+d+""+f);
        }else {
            System.out.println("Not Determined");
        }
    }
}
