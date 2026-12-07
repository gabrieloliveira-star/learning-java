package atividade2;
import java.util.Scanner;
public class Beecrowd1074 {
    public static void main(String []args){
        Scanner sc = new Scanner(System.in);
        int N = Integer.parseInt(sc.nextLine());
        for (int k = 0; k<N; k++){
            int num = Integer.parseInt(sc.nextLine());
            if(num == 0){
                System.out.println("NULL");
            }else if(num <0 & num %2 == 0){
                System.out.println("EVEN NEGATIVE");
            }else if(num < 0 & num%2 != 0){
                System.out.println("ODD NEGATIVE");
            }else if(num > 0 & num%2 == 0){
                System.out.println("EVEN POSITIVE");
            }else{
                System.out.println("ODD POSITIVE");
            }
        }sc.close();

    }
}
