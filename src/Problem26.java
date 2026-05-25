import java.util.Scanner;

public class Problem26 {
    public static void main(String[] args){
        Scanner scanner = new Scanner(System.in);
        int N = scanner.nextInt();
        // 1 day = 86400 sec | 1 hour = 3600 sec
        int days = N/86400;
        int hours = (N%86400)/3600;
        int minutes = (N%3600)/60;
        int seconds = N%60;
        System.out.println(days+ " Days "+hours+" Hours "+minutes+" Minutes "+seconds+" Seconds");
    }
}
