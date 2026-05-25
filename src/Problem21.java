import java.util.Scanner;

public class Problem21 {
    public static void main(String[] args){
        Scanner scanner = new Scanner(System.in);
        int k = scanner.nextInt();
        int h = scanner.nextInt();
        int m =(k*24*60)+(h*60);
        System.out.println(m+ " minutes");
    }
}
