import java.util.Scanner;

public class Problem1 {
public static void main(String[] args){
    Scanner scanner= new Scanner(System.in);
    int a = scanner.nextInt();
    int b = scanner.nextInt();
    int c = scanner.nextInt();

    int avg=(a+b+c)/3;
    System.out.println("Average is "+ avg);
}
}