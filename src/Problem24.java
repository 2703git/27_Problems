import java.util.Scanner;

public class Problem24 {
    public static void main(String[] args){
        Scanner scanner = new Scanner(System.in);
        double v = 750;
        double info = 1.8*1024*1024;
        double time = info/v;
        System.out.println("Seconds spent: "+time);
    }
}
