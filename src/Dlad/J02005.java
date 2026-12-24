package Dlad;

import java.util.Scanner;
import java.util.TreeSet;

public class J02005 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        if (!sc.hasNextInt()) return;
        int n = sc.nextInt();
        int m = sc.nextInt();

        TreeSet<Integer> setA = new TreeSet<>();
        for (int i = 0; i < n; i++) {
            setA.add(sc.nextInt());
        }

        TreeSet<Integer> setB = new TreeSet<>();
        for (int i = 0; i < m; i++) {
            setB.add(sc.nextInt());
        }

        setA.retainAll(setB);

        StringBuilder sb = new StringBuilder();
        for (int x : setA) {
            sb.append(x).append(" ");
        }
        System.out.println(sb.toString().trim());
    }
}