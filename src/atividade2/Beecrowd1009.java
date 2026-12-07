package atividade2;
import java.util.Scanner;
public class Beecrowd1009 {
    public static void main(String[] args){
        Scanner sc = new Scanner(System.in);
        String name = sc.nextLine();
        double salary = Double.parseDouble(sc.nextLine());
        double sales = Double.parseDouble(sc.nextLine());
        double total = salary + sales*0.15;
        System.out.printf("TOTAL = R$ %.2f\n",total);

        sc.close();
    }
}
