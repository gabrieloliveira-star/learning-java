package atividade2;
import java.util.Scanner;

public class Beecrowd1001 {
    public static void main(String[] args){
        Scanner sc = new Scanner(System.in);
        int B = sc.nextInt();
        sc.nextLine();
        int A = sc.nextInt();
        sc.nextLine();
        int sum = (A + B);
        System.out.println("X = "+sum);
        sc.close();
    }
}
