import java.util.Scanner;

public class Problem18 {
    public static void main(String[] args){
        Scanner scanner = new Scanner(System.in);
        int s = scanner.nextInt();
        int h = s/3600;
        int m = (s%3600)/60;
        System.out.println(h+ " hours "+ m+" minutes");
    }
}
