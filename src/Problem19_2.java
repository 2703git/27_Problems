import java.util.Scanner;

public class Problem19_2 {
    public static void main(String[] args){
        Scanner scanner = new Scanner(System.in);
        int a = scanner.nextInt();
        if (a>999){
            int b = (a%1000)/100;
            System.out.println(b);
        }else {
            System.out.println("Not determined");
        }
    }
}
