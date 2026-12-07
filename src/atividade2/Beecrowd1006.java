package atividade2;
import java.util.Scanner;

public class Beecrowd1006 {
    public static void main(String[] args){
        Scanner sc = new Scanner(System.in);
        double A = Double.parseDouble(sc.nextLine());
        double B = Double.parseDouble(sc.nextLine());
        double C = Double.parseDouble(sc.nextLine());
        double avg = (A*2 + B*3 + C*5)/10;
        System.out.printf("Media = %.1f\n"+avg);
        sc.close();

    }
}
