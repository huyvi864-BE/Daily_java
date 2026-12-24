package Dlad;
import java.util.Scanner;
public class J01009 {
    public static void main(String[] args){
        Scanner sc  = new Scanner(System.in);
        int n = sc.nextInt();
        long res =0;
        long giai_thua = 1;
        if (n > 20) return;
        for (int i = 1; i <= n; i++){
            giai_thua *= i;
            res += giai_thua;
        }
        System.out.print(res);
        sc.close();
    }
}
