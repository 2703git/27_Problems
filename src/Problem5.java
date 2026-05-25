import java.util.Scanner;

public class Problem5 {
    public static void main(String[] args){
        Scanner scanner = new Scanner(System.in);
        int A = scanner.nextInt();
        int B = scanner.nextInt();
        int C = scanner.nextInt();
        int newA=B;
        B=C;
        C=A;
        System.out.println("New values: "+ "\n"+newA+"\n"+B+"\n"+C);

    }
}
